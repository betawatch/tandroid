package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            wp7 w1 = wp7.w1(aee.w0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                w1.z3 = string;
                w1.d4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
