package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class RefererReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            zg7 s1 = zg7.s1(ygc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                s1.u3 = string;
                s1.Y3.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
