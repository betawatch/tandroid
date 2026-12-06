// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fu0(ou0 ou0Var, long j, byte b) {
        this.a = b;
        this.b = ou0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final ou0 ou0Var = this.b;
                final long j = this.c;
                ul.e3(new Runnable() { // from class: hu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        ou0 ou0Var2 = ou0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = ou0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                ou0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                yt7.f(ou0Var2.a).k(yt7.F3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = ou0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                ou0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                yt7.f(ou0Var2.a).k(yt7.F3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final ou0 ou0Var2 = this.b;
                final long j2 = this.c;
                ul.e3(new Runnable() { // from class: hu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        ou0 ou0Var22 = ou0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = ou0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                ou0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                yt7.f(ou0Var22.a).k(yt7.F3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = ou0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                ou0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                yt7.f(ou0Var22.a).k(yt7.F3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
