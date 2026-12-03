package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", ygc.t0);
            if (ygc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    fu7.l0.b(new st7(fu7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    fu7.l0.b(new st7(fu7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    ve4.b("set dismissDate of global to " + intExtra2);
                    ah7.s1(intExtra).Z3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                ve4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = ah7.s1(intExtra).Z3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
