package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class CallReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static void a() {
        String str = null;
        String string = pwa.q().getString("last_call_phone_number", null);
        if (string != null && System.currentTimeMillis() - pwa.q().getLong("last_call_time", 0L) < 54000000) {
            str = string;
        }
        if (str != null) {
            q28.e().k(q28.q4, str);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.PHONE_STATE") && TelephonyManager.EXTRA_STATE_RINGING.equals(intent.getStringExtra("state"))) {
            String i = wm8.i(intent.getStringExtra("incoming_number"), false);
            pwa.q().edit().putString("last_call_phone_number", i).putLong("last_call_time", System.currentTimeMillis()).apply();
            q28.e().k(q28.q4, i);
        }
    }
}
