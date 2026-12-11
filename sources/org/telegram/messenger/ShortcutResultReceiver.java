package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", djc.t0);
        xkc xkcVar = (xkc) rx6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (xkcVar != null) {
            am.f3(new so0(xkcVar, (byte) 12));
        }
    }
}
