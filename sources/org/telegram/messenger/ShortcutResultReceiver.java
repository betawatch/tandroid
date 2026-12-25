package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", yuc.w0);
        cxc cxcVar = (cxc) i57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (cxcVar != null) {
            cn.g3(new hq0(cxcVar, (byte) 12));
        }
    }
}
