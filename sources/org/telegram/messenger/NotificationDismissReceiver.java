package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", zhf.w0);
            if (zhf.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    vu7.o0.b(new ju7(vu7.o(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    vu7.o0.b(new ju7(vu7.o(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    qe4.b("set dismissDate of global to " + intExtra2);
                    gg7.w1(intExtra).c4.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                qe4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = gg7.w1(intExtra).c4.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
