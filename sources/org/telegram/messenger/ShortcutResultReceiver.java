package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", yhf.w0);
        xjf xjfVar = (xjf) ut6.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (xjfVar != null) {
            pm.h3(new xo0(xjfVar, (byte) 12));
        }
    }
}
