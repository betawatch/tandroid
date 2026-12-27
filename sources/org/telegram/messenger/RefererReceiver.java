package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            kq7 w1 = kq7.w1(mfe.w0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                w1.z3 = string;
                w1.d4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
