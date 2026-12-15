package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", dlc.t0);
        xmc xmcVar = (xmc) py6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (xmcVar != null) {
            bm.f3(new so0(xmcVar, (byte) 12));
        }
    }
}
