package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", zhf.w0);
        yjf yjfVar = (yjf) cw6.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (yjfVar != null) {
            pm.h3(new ap0(yjfVar, (byte) 12));
        }
    }
}
