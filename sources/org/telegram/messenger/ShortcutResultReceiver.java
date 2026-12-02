package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", dgc.t0);
        vhc vhcVar = (vhc) nv6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (vhcVar != null) {
            gl.d3(new un0(vhcVar, (byte) 13));
        }
    }
}
