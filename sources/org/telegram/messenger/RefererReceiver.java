package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            rd7 w1 = rd7.w1(yhf.w0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                w1.z3 = string;
                w1.d4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
