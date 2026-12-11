package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", djc.t0);
            if (djc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    pw7.l0.b(new dw7(pw7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    pw7.l0.b(new dw7(pw7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    lf4.b("set dismissDate of global to " + intExtra2);
                    li7.s1(intExtra).Z3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                lf4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = li7.s1(intExtra).Z3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
