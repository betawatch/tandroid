package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class CallReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static void a() {
        String str = null;
        String string = yda.q().getString("last_call_phone_number", null);
        if (string != null && System.currentTimeMillis() - yda.q().getLong("last_call_time", 0L) < 54000000) {
            str = string;
        }
        if (str != null) {
            jq7.e().k(jq7.q4, str);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.PHONE_STATE") && TelephonyManager.EXTRA_STATE_RINGING.equals(intent.getStringExtra("state"))) {
            String i = x98.i(intent.getStringExtra("incoming_number"), false);
            yda.q().edit().putString("last_call_phone_number", i).putLong("last_call_time", System.currentTimeMillis()).apply();
            jq7.e().k(jq7.q4, i);
        }
    }
}
