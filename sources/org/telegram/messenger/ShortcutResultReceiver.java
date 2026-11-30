package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", wec.t0);
        ngc ngcVar = (ngc) qu6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (ngcVar != null) {
            hl.d3(new jn0(ngcVar, (byte) 13));
        }
    }
}
