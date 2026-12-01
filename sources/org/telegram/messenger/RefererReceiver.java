package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            fg7 s1 = fg7.s1(bgc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                s1.u3 = string;
                s1.Y3.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
