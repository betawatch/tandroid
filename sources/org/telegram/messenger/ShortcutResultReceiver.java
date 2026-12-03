package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ygc.t0);
        qic qicVar = (qic) hw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (qicVar != null) {
            ol.d3(new go0(qicVar, (byte) 13));
        }
    }
}
