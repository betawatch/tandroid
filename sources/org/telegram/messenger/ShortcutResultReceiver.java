package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ztc.w0);
        yvc yvcVar = (yvc) l47.d0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (yvcVar != null) {
            cm.f3(new ip0(yvcVar, (byte) 12));
        }
    }
}
