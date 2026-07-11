package com.hackathon.financialcoach

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hackathon.financialcoach.auth.GoogleAuthManager
import com.hackathon.financialcoach.ui.LoginScreen
import com.hackathon.financialcoach.ui.theme.FinancialCoachAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val authManager = GoogleAuthManager(this)

        setContent {
            FinancialCoachAppTheme {
                val user by authManager.userState.collectAsState()
                val scope = rememberCoroutineScope()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        if (user == null) {
                            LoginScreen(
                                onSignInClick = {
                                    scope.launch {
                                        authManager.signIn()
                                    }
                                }
                            )
                        } else {
                            MainScreen(
                                user = user!!,
                                onSignOutClick = {
                                    scope.launch {
                                        authManager.signOut()
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreen(user: GoogleAuthManager.User, onSignOutClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Hello, ${user.displayName ?: "User"}!", style = MaterialTheme.typography.headlineSmall)
        Text(text = "Email: ${user.email ?: "N/A"}")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onSignOutClick) {
            Text(text = "Sign Out")
        }
    }
}
