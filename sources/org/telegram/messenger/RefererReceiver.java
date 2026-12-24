package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            pk7 u1 = pk7.u1(znc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                u1.w3 = string;
                u1.a4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
