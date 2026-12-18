package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", ztc.w0);
            if (ztc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    t38.o0.b(new h38(t38.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    t38.o0.b(new h38(t38.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    pj4.b("set dismissDate of global to " + intExtra2);
                    ep7.s1(intExtra).c4.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                pj4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = ep7.s1(intExtra).c4.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
