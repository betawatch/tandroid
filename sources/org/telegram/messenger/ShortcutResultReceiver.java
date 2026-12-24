package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", znc.t0);
        cqc cqcVar = (cqc) uz6.e0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (cqcVar != null) {
            bm.g3(new qo0(cqcVar, (byte) 12));
        }
    }
}
