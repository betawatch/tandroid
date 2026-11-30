package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", pdc.t0);
        gfc gfcVar = (gfc) ot6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (gfcVar != null) {
            gl.d3(new jn0(gfcVar, (byte) 13));
        }
    }
}
