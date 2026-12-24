package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.AutoMessageHeardReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class AutoMessageHeardReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a.v();
        final long longExtra = intent.getLongExtra("dialog_id", 0L);
        final int intExtra = intent.getIntExtra("max_id", 0);
        final int intExtra2 = intent.getIntExtra("currentAccount", 0);
        if (longExtra == 0 || intExtra == 0 || !hwc.q(intExtra2)) {
            return;
        }
        final k5 a2 = k5.a(intExtra2);
        if (km3.D(longExtra)) {
            if (pq7.v1(a2.a).a2(Long.valueOf(longExtra)) == null) {
                final byte b = 0;
                Utilities.e.b(new Runnable() { // from class: v90
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                k5 k5Var = a2;
                                et7 a0 = et7.a0(k5Var.a);
                                long j = longExtra;
                                cn.g3(new w90(k5Var, a0.j0(j), intExtra2, j, intExtra, (byte) 0));
                                break;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                k5 k5Var2 = a2;
                                et7 a02 = et7.a0(k5Var2.a);
                                long j2 = longExtra;
                                cn.g3(new w90(k5Var2, a02.Q(-j2), intExtra2, j2, intExtra, (byte) 1));
                                break;
                        }
                    }
                });
                return;
            }
        } else if (km3.y(longExtra) && pq7.v1(a2.a).N0(Long.valueOf(-longExtra)) == null) {
            final byte b2 = 1;
            Utilities.e.b(new Runnable() { // from class: v90
                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            int i = AutoMessageHeardReceiver.a;
                            k5 k5Var = a2;
                            et7 a0 = et7.a0(k5Var.a);
                            long j = longExtra;
                            cn.g3(new w90(k5Var, a0.j0(j), intExtra2, j, intExtra, (byte) 0));
                            break;
                        default:
                            int i2 = AutoMessageHeardReceiver.a;
                            k5 k5Var2 = a2;
                            et7 a02 = et7.a0(k5Var2.a);
                            long j2 = longExtra;
                            cn.g3(new w90(k5Var2, a02.Q(-j2), intExtra2, j2, intExtra, (byte) 1));
                            break;
                    }
                }
            });
            return;
        }
        pq7.v1(intExtra2).v3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
        pq7.v1(intExtra2).F3(longExtra, 0L);
    }
}
