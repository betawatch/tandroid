package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.AutoMessageHeardReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AutoMessageHeardReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a.v();
        final long longExtra = intent.getLongExtra("dialog_id", 0L);
        final int intExtra = intent.getIntExtra("max_id", 0);
        final int intExtra2 = intent.getIntExtra("currentAccount", 0);
        if (longExtra == 0 || intExtra == 0 || !zhf.q(intExtra2)) {
            return;
        }
        final l5 a2 = l5.a(intExtra2);
        if (nth.D(longExtra)) {
            if (gg7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                final byte b = 0;
                Utilities.e.b(new Runnable() { // from class: y80
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                l5 l5Var = a2;
                                wi7 c0 = wi7.c0(l5Var.a);
                                long j = longExtra;
                                pm.h3(new z80(l5Var, c0.l0(j), intExtra2, j, intExtra, (byte) 0));
                                break;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                l5 l5Var2 = a2;
                                wi7 c02 = wi7.c0(l5Var2.a);
                                long j2 = longExtra;
                                pm.h3(new z80(l5Var2, c02.S(-j2), intExtra2, j2, intExtra, (byte) 1));
                                break;
                        }
                    }
                });
                return;
            }
        } else if (nth.y(longExtra) && gg7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
            final byte b2 = 1;
            Utilities.e.b(new Runnable() { // from class: y80
                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            int i = AutoMessageHeardReceiver.a;
                            l5 l5Var = a2;
                            wi7 c0 = wi7.c0(l5Var.a);
                            long j = longExtra;
                            pm.h3(new z80(l5Var, c0.l0(j), intExtra2, j, intExtra, (byte) 0));
                            break;
                        default:
                            int i2 = AutoMessageHeardReceiver.a;
                            l5 l5Var2 = a2;
                            wi7 c02 = wi7.c0(l5Var2.a);
                            long j2 = longExtra;
                            pm.h3(new z80(l5Var2, c02.S(-j2), intExtra2, j2, intExtra, (byte) 1));
                            break;
                    }
                }
            });
            return;
        }
        gg7.w1(intExtra2).u3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
        gg7.w1(intExtra2).E3(longExtra, 0L);
    }
}
