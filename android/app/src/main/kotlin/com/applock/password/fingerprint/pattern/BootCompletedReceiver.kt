package com.applock.password.fingerprint.pattern

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (Intent.ACTION_BOOT_COMPLETED == intent.action) {
            val serviceIntent = Intent(context, ForegroundLockService::class.java)
            context.startForegroundService(serviceIntent)
        }
    }
} 