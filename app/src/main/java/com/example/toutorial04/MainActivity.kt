package com.example.toutorial04

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var editUserName : EditText
    lateinit var editPassword : EditText
    lateinit var btnLogin : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editUserName = findViewById(R.id.edit_UserName)
        editPassword = findViewById(R.id.edit_Password)
        btnLogin = findViewById(R.id.btn_login)

        btnLogin.setOnClickListener(){
            loginSuccess()
        }
    }

    private fun loginSuccess(){
        val usename =editUserName.text.toString()


        Toast.makeText( this, "Hello. ${editUserName.text.toString()}",Toast.LENGTH_LONG).show()


       // var intent = Intent( this , LoginSuccessActivity::class.java
        //startActivty(intent)
    }

}