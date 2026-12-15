package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ilc.t0);
        cnc cncVar = (cnc) sy6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (cncVar != null) {
            bm.f3(new so0(cncVar, (byte) 12));
        }
    }
}
