package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", hwc.w0);
            if (hwc.q(intExtra)) {
                long longExtra = intent.getLongExtra("dialogId", 0L);
                int intExtra2 = intent.getIntExtra("messageDate", 0);
                if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                    h58.o0.b(new v48(h58.n(intExtra), (byte) 8));
                    return;
                }
                if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                    h58.o0.b(new v48(h58.n(intExtra), (byte) 6));
                    return;
                }
                if (longExtra == 0) {
                    tk4.b("set dismissDate of global to " + intExtra2);
                    pq7.v1(intExtra).c4.edit().putInt("dismissDate", intExtra2).commit();
                    return;
                }
                tk4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = pq7.v1(intExtra).c4.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
