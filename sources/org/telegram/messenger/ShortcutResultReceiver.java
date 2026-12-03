package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ygc.t0);
        qic qicVar = (qic) iw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (qicVar != null) {
            pl.e3(new ho0(qicVar, (byte) 13));
        }
    }
}
