package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", uic.t0);
        mkc mkcVar = (mkc) yw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (mkcVar != null) {
            ul.e3(new mo0(mkcVar, (byte) 13));
        }
    }
}
