package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
