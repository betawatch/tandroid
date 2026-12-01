package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", bgc.t0);
        shc shcVar = (shc) ov6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (shcVar != null) {
            gl.d3(new un0(shcVar, (byte) 13));
        }
    }
}
