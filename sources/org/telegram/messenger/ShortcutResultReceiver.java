package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", mfe.w0);
        qhe qheVar = (qhe) q57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (qheVar != null) {
            an.h3(new eq0(qheVar, (byte) 12));
        }
    }
}
