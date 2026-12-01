package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", bgc.t0);
            if (bgc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    ot7.l0.c(new bt7(ot7.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    ot7.l0.c(new bt7(ot7.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    ae4.b("set dismissDate of global to " + intExtra2);
                    fg7.s1(intExtra).X3.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                ae4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = fg7.s1(intExtra).X3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
