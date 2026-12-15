package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", dlc.t0);
            if (dlc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    px7.l0.b(new dx7(px7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    px7.l0.b(new dx7(px7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    bg4.b("set dismissDate of global to " + intExtra2);
                    lj7.s1(intExtra).Z3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                bg4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = lj7.s1(intExtra).Z3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
