package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", nic.t0);
        fkc fkcVar = (fkc) sw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (fkcVar != null) {
            pl.e3(new ho0(fkcVar, (byte) 13));
        }
    }
}
