package com.example.memoappwithkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform