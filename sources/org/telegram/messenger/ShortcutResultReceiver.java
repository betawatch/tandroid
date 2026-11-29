package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", aec.t0);
        rfc rfcVar = (rfc) iu6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (rfcVar != null) {
            hm.c3(new jo0(rfcVar, (byte) 13));
        }
    }
}
