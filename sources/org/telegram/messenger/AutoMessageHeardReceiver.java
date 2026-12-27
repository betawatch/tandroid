package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.AutoMessageHeardReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class AutoMessageHeardReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a.v();
        final long longExtra = intent.getLongExtra("dialog_id", 0L);
        final int intExtra = intent.getIntExtra("max_id", 0);
        final int intExtra2 = intent.getIntExtra("currentAccount", 0);
        if (longExtra == 0 || intExtra == 0 || !aee.q(intExtra2)) {
            return;
        }
        final k5 a2 = k5.a(intExtra2);
        if (cm3.D(longExtra)) {
            if (wp7.w1(a2.a).b2(Long.valueOf(longExtra)) == null) {
                final byte b = 0;
                Utilities.e.b(new Runnable() { // from class: t90
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                int i = AutoMessageHeardReceiver.a;
                                k5 k5Var = a2;
                                ms7 b0 = ms7.b0(k5Var.a);
                                long j = longExtra;
                                an.h3(new u90(k5Var, b0.k0(j), intExtra2, j, intExtra, (byte) 0));
                                break;
                            default:
                                int i2 = AutoMessageHeardReceiver.a;
                                k5 k5Var2 = a2;
                                ms7 b02 = ms7.b0(k5Var2.a);
                                long j2 = longExtra;
                                an.h3(new u90(k5Var2, b02.R(-j2), intExtra2, j2, intExtra, (byte) 1));
                                break;
                        }
                    }
                });
                return;
            }
        } else if (cm3.y(longExtra) && wp7.w1(a2.a).O0(Long.valueOf(-longExtra)) == null) {
            final byte b2 = 1;
            Utilities.e.b(new Runnable() { // from class: t90
                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            int i = AutoMessageHeardReceiver.a;
                            k5 k5Var = a2;
                            ms7 b0 = ms7.b0(k5Var.a);
                            long j = longExtra;
                            an.h3(new u90(k5Var, b0.k0(j), intExtra2, j, intExtra, (byte) 0));
                            break;
                        default:
                            int i2 = AutoMessageHeardReceiver.a;
                            k5 k5Var2 = a2;
                            ms7 b02 = ms7.b0(k5Var2.a);
                            long j2 = longExtra;
                            an.h3(new u90(k5Var2, b02.R(-j2), intExtra2, j2, intExtra, (byte) 1));
                            break;
                    }
                }
            });
            return;
        }
        wp7.w1(intExtra2).w3(longExtra, intExtra, intExtra, 0, false, 0L, 0, true, 0);
        wp7.w1(intExtra2).G3(longExtra, 0L);
    }
}
