package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", glc.t0);
        zmc zmcVar = (zmc) qy6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (zmcVar != null) {
            bm.f3(new so0(zmcVar, (byte) 12));
        }
    }
}
