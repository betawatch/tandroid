package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", aee.w0);
        ege egeVar = (ege) c57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (egeVar != null) {
            an.h3(new eq0(egeVar, (byte) 12));
        }
    }
}
