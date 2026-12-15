package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", wkc.t0);
            if (wkc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    mx7.l0.b(new ax7(mx7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    mx7.l0.b(new ax7(mx7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    zf4.b("set dismissDate of global to " + intExtra2);
                    ij7.s1(intExtra).Z3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                zf4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = ij7.s1(intExtra).Z3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
