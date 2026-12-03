package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            yg7 s1 = yg7.s1(xgc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                s1.u3 = string;
                s1.Y3.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
