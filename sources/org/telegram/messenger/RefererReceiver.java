package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            cq7 w1 = cq7.w1(yuc.w0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                w1.z3 = string;
                w1.d4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
