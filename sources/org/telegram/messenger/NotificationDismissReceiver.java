package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", dgc.t0);
            if (dgc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    pt7.l0.c(new ct7(pt7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    pt7.l0.c(new ct7(pt7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    zd4.b("set dismissDate of global to " + intExtra2);
                    fg7.s1(intExtra).X3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                zd4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = fg7.s1(intExtra).X3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
