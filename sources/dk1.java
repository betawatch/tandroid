// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;

    public /* synthetic */ dk1(vk1 vk1Var, byte b) {
        this.a = b;
        this.b = vk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        bm.f3(new zj1(vk1Var, (byte) 3));
                        lj7.s1(vk1Var.o0).Z3((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    bm.f3(new fk1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                bm.f3(new Runnable() { // from class: gk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        vk1 vk1Var2 = vk1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    vk1Var2.l1 = sbb.h0(tL_payments_starsRevenueStats.top_hours_graph, hi6.M0(2131748113, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    vk1Var2.m1 = sbb.h0(statsGraph, hi6.M0(2131748112, null), 2, false);
                                    ebb ebbVar = vk1Var2.l1;
                                    if (ebbVar != null) {
                                        ebbVar.n = true;
                                    }
                                    vk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    vk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    vk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(f73.h).withEndAction(new zj1(vk1Var2, (byte) 5)).start();
                                    vk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    vk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: gk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        vk1 vk1Var2 = vk1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    vk1Var2.l1 = sbb.h0(tL_payments_starsRevenueStats.top_hours_graph, hi6.M0(2131748113, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    vk1Var2.m1 = sbb.h0(statsGraph, hi6.M0(2131748112, null), 2, false);
                                    ebb ebbVar = vk1Var2.l1;
                                    if (ebbVar != null) {
                                        ebbVar.n = true;
                                    }
                                    vk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    vk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    vk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(f73.h).withEndAction(new zj1(vk1Var2, (byte) 5)).start();
                                    vk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    vk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
