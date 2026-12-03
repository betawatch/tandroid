package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            ah7 s1 = ah7.s1(ygc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                s1.w3 = string;
                s1.a4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
