package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", hwc.w0);
        kyc kycVar = (kyc) x57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (kycVar != null) {
            cn.g3(new iq0(kycVar, (byte) 12));
        }
    }
}
