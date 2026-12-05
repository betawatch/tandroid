// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ au0(ju0 ju0Var, long j, byte b) {
        this.a = b;
        this.b = ju0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final ju0 ju0Var = this.b;
                final long j = this.c;
                pl.e3(new Runnable() { // from class: cu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        ju0 ju0Var2 = ju0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = ju0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                ju0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                rt7.f(ju0Var2.a).k(rt7.F3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = ju0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                ju0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                rt7.f(ju0Var2.a).k(rt7.F3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final ju0 ju0Var2 = this.b;
                final long j2 = this.c;
                pl.e3(new Runnable() { // from class: cu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        ju0 ju0Var22 = ju0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = ju0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                ju0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                rt7.f(ju0Var22.a).k(rt7.F3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = ju0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                ju0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                rt7.f(ju0Var22.a).k(rt7.F3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
