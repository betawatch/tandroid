package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", mfe.w0);
            if (mfe.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    c58.o0.b(new q48(c58.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    c58.o0.b(new q48(c58.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    mk4.b("set dismissDate of global to " + intExtra2);
                    kq7.w1(intExtra).c4.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                mk4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = kq7.w1(intExtra).c4.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
