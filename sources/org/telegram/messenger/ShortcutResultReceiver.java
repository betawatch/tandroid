package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", t9f.w0);
        ubf ubfVar = (ubf) zz6.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (ubfVar != null) {
            nm.h3(new gp0(ubfVar, (byte) 12));
        }
    }
}
