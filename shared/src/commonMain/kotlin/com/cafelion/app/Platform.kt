package com.cafelion.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
