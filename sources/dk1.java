// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                        xi7.s1(vk1Var.o0).Z3((TLRPC.Updates) tLObject, false);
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
                                    vk1Var2.l1 = hab.g0(tL_payments_starsRevenueStats.top_hours_graph, kh6.M0(2131748137, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    vk1Var2.m1 = hab.g0(statsGraph, kh6.M0(2131748136, null), 2, false);
                                    t9b t9bVar = vk1Var2.l1;
                                    if (t9bVar != null) {
                                        t9bVar.n = true;
                                    }
                                    vk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    vk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    vk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(t63.h).withEndAction(new zj1(vk1Var2, (byte) 5)).start();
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
                                    vk1Var2.l1 = hab.g0(tL_payments_starsRevenueStats.top_hours_graph, kh6.M0(2131748137, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    vk1Var2.m1 = hab.g0(statsGraph, kh6.M0(2131748136, null), 2, false);
                                    t9b t9bVar = vk1Var2.l1;
                                    if (t9bVar != null) {
                                        t9bVar.n = true;
                                    }
                                    vk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    vk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    vk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(t63.h).withEndAction(new zj1(vk1Var2, (byte) 5)).start();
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
