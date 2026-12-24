package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class NotificationsDisabledReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_ID");
            boolean booleanExtra = intent.getBooleanExtra("android.app.extra.BLOCKED_STATE", false);
            if (TextUtils.isEmpty(stringExtra) || stringExtra.contains("_ia_")) {
                return;
            }
            String[] split = stringExtra.split("_");
            if (split.length >= 3) {
                a.v();
                int intValue = Utilities.z(split[0]).intValue();
                if (intValue < 0 || intValue >= 4) {
                    return;
                }
                if (l21.a) {
                    zf4.b("received disabled notification channel event for " + stringExtra + " state = " + booleanExtra);
                }
                if (SystemClock.elapsedRealtime() - vy7.n(k5.a(intValue).a).P <= 1000) {
                    if (l21.a) {
                        zf4.b("received disable notification event right after creating notification channel, ignoring");
                        return;
                    }
                    return;
                }
                SharedPreferences d = k5.a(intValue).d();
                boolean startsWith = split[1].startsWith("channel");
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (startsWith) {
                    if (!stringExtra.equals(d.getString("channels", null))) {
                        return;
                    }
                    if (l21.a) {
                        zf4.b("apply channel{channel} " + stringExtra + " state");
                    }
                    d.edit().putInt(vy7.k(2), booleanExtra ? Integer.MAX_VALUE : 0).commit();
                    vy7.n(k5.a(intValue).a).b0(2);
                } else if (split[1].startsWith("groups")) {
                    if (!stringExtra.equals(d.getString("groups", null))) {
                        return;
                    }
                    if (l21.a) {
                        zf4.b("apply channel{groups} " + stringExtra + " state");
                    }
                    SharedPreferences.Editor edit = d.edit();
                    String k = vy7.k(0);
                    if (!booleanExtra) {
                        i = 0;
                    }
                    edit.putInt(k, i).commit();
                    vy7.n(k5.a(intValue).a).b0(0);
                } else if (split[1].startsWith("private")) {
                    if (!stringExtra.equals(d.getString("private", null))) {
                        return;
                    }
                    if (l21.a) {
                        zf4.b("apply channel{private} " + stringExtra + " state");
                    }
                    d.edit().putInt(vy7.k(1), booleanExtra ? Integer.MAX_VALUE : 0).commit();
                    vy7.n(k5.a(intValue).a).b0(1);
                } else if (!split[1].startsWith("stories")) {
                    long longValue = Utilities.A(split[1]).longValue();
                    if (longValue == 0) {
                        return;
                    }
                    String p = vy7.p(longValue, 0L, false);
                    if (!stringExtra.equals(d.getString("org.telegram.key" + longValue, null))) {
                        return;
                    }
                    if (l21.a) {
                        zf4.b("apply channel{else} " + stringExtra + " state");
                    }
                    SharedPreferences.Editor edit2 = d.edit();
                    edit2.putInt(o40.j("notify2_", p), booleanExtra ? 2 : 0);
                    if (!booleanExtra) {
                        edit2.remove("notifyuntil_" + p);
                    }
                    edit2.commit();
                    vy7.n(k5.a(intValue).a).c0(longValue, 0L, true);
                } else {
                    if (!stringExtra.equals(d.getString("stories", null))) {
                        return;
                    }
                    if (l21.a) {
                        zf4.b("apply channel{stories} " + stringExtra + " state");
                    }
                    d.edit().putBoolean(vy7.k(3), !booleanExtra).commit();
                    vy7.n(k5.a(intValue).a).b0(1);
                }
                ConnectionsManager.getInstance(k5.a(intValue).a).resumeNetworkMaybe();
            }
        }
    }
}
