package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", b6f.w0);
        d8f d8fVar = (d8f) sy6.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (d8fVar != null) {
            nm.h3(new gp0(d8fVar, (byte) 12));
        }
    }
}
