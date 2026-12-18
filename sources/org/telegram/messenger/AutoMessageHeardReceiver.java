package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.AutoMessageHeardReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class AutoMessageHeardReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a.v();
        final long longExtra = intent.getLongExtra("dialog_id", 0L);
        final int intExtra = intent.getIntExtra("max_id", 0);
        final int intExtra2 = intent.getIntExtra("currentAccount", 0);
        if (longExtra == 0 || intExtra == 0 || !ztc.q(intExtra2)) {
            return;
        }
        final k5 a2 = k5.a(intExtra2);
        if (gl3.D(longExtra)) {
            if (ep7.s1(a2.a).X1(Long.valueOf(longExtra)) == null) {
                final byte b = 0;
                Utilities.e.b(new Runnable() { // from class: v80
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                k5 k5Var = a2;
                                sr7 a0 = sr7.a0(k5Var.a);
                                long j = longExtra;
                                cm.f3(new w80(k5Var, a0.j0(j), intExtra2, j, intExtra, (byte) 0));
                                break;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                k5 k5Var2 = a2;
                                sr7 a02 = sr7.a0(k5Var2.a);
                                long j2 = longExtra;
                                cm.f3(new w80(k5Var2, a02.Q(-j2), intExtra2, j2, intExtra, (byte) 1));
                                break;
                        }
                    }
                });
                return;
            }
        } else if (gl3.y(longExtra) && ep7.s1(a2.a).M0(Long.valueOf(-longExtra)) == null) {
            final byte b2 = 1;
            Utilities.e.b(new Runnable() { // from class: v80
                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            int i = AutoMessageHeardReceiver.a;
                            k5 k5Var = a2;
                            sr7 a0 = sr7.a0(k5Var.a);
                            long j = longExtra;
                            cm.f3(new w80(k5Var, a0.j0(j), intExtra2, j, intExtra, (byte) 0));
                            break;
                        default:
                            int i2 = AutoMessageHeardReceiver.a;
                            k5 k5Var2 = a2;
                            sr7 a02 = sr7.a0(k5Var2.a);
                            long j2 = longExtra;
                            cm.f3(new w80(k5Var2, a02.Q(-j2), intExtra2, j2, intExtra, (byte) 1));
                            break;
                    }
                }
            });
            return;
        }
        ep7.s1(intExtra2).r3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
        ep7.s1(intExtra2).B3(longExtra, 0L);
    }
}
