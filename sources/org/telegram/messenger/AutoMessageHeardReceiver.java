package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.AutoMessageHeardReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class AutoMessageHeardReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public static void a(l5 l5Var, long j, long j2, int i) {
        long j3;
        long j4;
        int i2 = l5Var.a;
        rd7 w1 = rd7.w1(i2);
        if (j2 != 0) {
            w1.u3(j, i, i, 0, false, j2, 0, true, 0);
            hg7.c0(i2).l2(i, 0, -j, j2);
            j3 = j2;
            is7.o(i2).Q(null, j, 0, i, false);
            j4 = j;
            w1 = w1;
        } else {
            j3 = j2;
            j4 = j;
            w1.u3(j4, i, i, 0, false, 0L, 0, true, 0);
        }
        w1.E3(j4, j3);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a.v();
        final long longExtra = intent.getLongExtra("dialog_id", 0L);
        final int intExtra = intent.getIntExtra("max_id", 0);
        final long longExtra2 = intent.getLongExtra("topic_id", 0L);
        int intExtra2 = intent.getIntExtra("currentAccount", 0);
        if (longExtra == 0 || intExtra == 0 || !yhf.q(intExtra2)) {
            return;
        }
        final l5 a2 = l5.a(intExtra2);
        if (pth.D(longExtra)) {
            if (rd7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                final byte b = 0;
                Utilities.e.b(new Runnable() { // from class: x80
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                l5 l5Var = a2;
                                hg7 c0 = hg7.c0(l5Var.a);
                                long j = longExtra;
                                pm.h3(new y80(l5Var, c0.l0(j), j, longExtra2, intExtra, (byte) 1));
                                break;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                l5 l5Var2 = a2;
                                hg7 c02 = hg7.c0(l5Var2.a);
                                long j2 = longExtra;
                                pm.h3(new y80(l5Var2, c02.S(-j2), j2, longExtra2, intExtra, (byte) 0));
                                break;
                        }
                    }
                });
                return;
            }
        } else if (pth.y(longExtra) && rd7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
            final byte b2 = 1;
            Utilities.e.b(new Runnable() { // from class: x80
                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            int i = AutoMessageHeardReceiver.a;
                            l5 l5Var = a2;
                            hg7 c0 = hg7.c0(l5Var.a);
                            long j = longExtra;
                            pm.h3(new y80(l5Var, c0.l0(j), j, longExtra2, intExtra, (byte) 1));
                            break;
                        default:
                            int i2 = AutoMessageHeardReceiver.a;
                            l5 l5Var2 = a2;
                            hg7 c02 = hg7.c0(l5Var2.a);
                            long j2 = longExtra;
                            pm.h3(new y80(l5Var2, c02.S(-j2), j2, longExtra2, intExtra, (byte) 0));
                            break;
                    }
                }
            });
            return;
        }
        a(a2, longExtra, longExtra2, intExtra);
    }
}
