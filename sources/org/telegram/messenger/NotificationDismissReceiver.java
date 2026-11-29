package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", aec.t0);
            if (aec.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    nr7.l0.c(new ar7(nr7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    nr7.l0.c(new ar7(nr7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    fd4.b("set dismissDate of global to " + intExtra2);
                    ye7.t1(intExtra).X3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                fd4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = ye7.t1(intExtra).X3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
