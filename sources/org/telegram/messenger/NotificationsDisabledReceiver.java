package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                int intValue = Utilities.A(split[0]).intValue();
                if (intValue < 0 || intValue >= 4) {
                    return;
                }
                if (n21.a) {
                    qe4.b("received disabled notification channel event for " + stringExtra + " state = " + booleanExtra);
                }
                if (SystemClock.elapsedRealtime() - vu7.o(l5.a(intValue).a).S <= 1000) {
                    if (n21.a) {
                        qe4.b("received disable notification event right after creating notification channel, ignoring");
                        return;
                    }
                    return;
                }
                SharedPreferences d = l5.a(intValue).d();
                boolean startsWith = split[1].startsWith("channel");
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (startsWith) {
                    if (!stringExtra.equals(d.getString("channels", null))) {
                        return;
                    }
                    if (n21.a) {
                        qe4.b("apply channel{channel} " + stringExtra + " state");
                    }
                    d.edit().putInt(vu7.l(2), booleanExtra ? Integer.MAX_VALUE : 0).commit();
                    vu7.o(l5.a(intValue).a).f0(2);
                } else if (split[1].startsWith("groups")) {
                    if (!stringExtra.equals(d.getString("groups", null))) {
                        return;
                    }
                    if (n21.a) {
                        qe4.b("apply channel{groups} " + stringExtra + " state");
                    }
                    SharedPreferences.Editor edit = d.edit();
                    String l = vu7.l(0);
                    if (!booleanExtra) {
                        i = 0;
                    }
                    edit.putInt(l, i).commit();
                    vu7.o(l5.a(intValue).a).f0(0);
                } else if (split[1].startsWith("private")) {
                    if (!stringExtra.equals(d.getString("private", null))) {
                        return;
                    }
                    if (n21.a) {
                        qe4.b("apply channel{private} " + stringExtra + " state");
                    }
                    d.edit().putInt(vu7.l(1), booleanExtra ? Integer.MAX_VALUE : 0).commit();
                    vu7.o(l5.a(intValue).a).f0(1);
                } else if (!split[1].startsWith("stories")) {
                    long longValue = Utilities.B(split[1]).longValue();
                    if (longValue == 0) {
                        return;
                    }
                    String r = vu7.r(longValue, 0L, false);
                    if (!stringExtra.equals(d.getString("org.telegram.key" + longValue, null))) {
                        return;
                    }
                    if (n21.a) {
                        qe4.b("apply channel{else} " + stringExtra + " state");
                    }
                    SharedPreferences.Editor edit2 = d.edit();
                    edit2.putInt(c50.i("notify2_", r), booleanExtra ? 2 : 0);
                    if (!booleanExtra) {
                        edit2.remove("notifyuntil_" + r);
                    }
                    edit2.commit();
                    vu7.o(l5.a(intValue).a).g0(longValue, 0L, true);
                } else {
                    if (!stringExtra.equals(d.getString("stories", null))) {
                        return;
                    }
                    if (n21.a) {
                        qe4.b("apply channel{stories} " + stringExtra + " state");
                    }
                    d.edit().putBoolean(vu7.l(3), !booleanExtra).commit();
                    vu7.o(l5.a(intValue).a).f0(1);
                }
                ConnectionsManager.getInstance(l5.a(intValue).a).resumeNetworkMaybe();
            }
        }
    }
}
