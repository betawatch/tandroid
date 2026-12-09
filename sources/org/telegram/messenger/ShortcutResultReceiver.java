package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", njc.t0);
        glc glcVar = (glc) dy6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (glcVar != null) {
            bm.f3(new ro0(glcVar, (byte) 12));
        }
    }
}
