// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ku0(tu0 tu0Var, long j, byte b) {
        this.a = b;
        this.b = tu0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final tu0 tu0Var = this.b;
                final long j = this.c;
                bm.f3(new Runnable() { // from class: mu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        tu0 tu0Var2 = tu0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = tu0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                tu0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                dv7.f(tu0Var2.a).k(dv7.F3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = tu0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                tu0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                dv7.f(tu0Var2.a).k(dv7.F3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final tu0 tu0Var2 = this.b;
                final long j2 = this.c;
                bm.f3(new Runnable() { // from class: mu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        tu0 tu0Var22 = tu0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = tu0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                tu0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                dv7.f(tu0Var22.a).k(dv7.F3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = tu0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                tu0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                dv7.f(tu0Var22.a).k(dv7.F3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
