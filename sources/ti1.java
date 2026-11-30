// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;

    public /* synthetic */ ti1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        hl.d3(new pi1(kj1Var, (byte) 3));
                        ef7.s1(kj1Var.o0).Y3((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    hl.d3(new vi1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                hl.d3(new Runnable() { // from class: wi1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        kj1 kj1Var2 = kj1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    kj1Var2.l1 = q5b.f0(tL_payments_starsRevenueStats.top_hours_graph, xd6.M0(2131748148, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    kj1Var2.m1 = q5b.f0(statsGraph, xd6.M0(2131748147, null), 2, false);
                                    c5b c5bVar = kj1Var2.l1;
                                    if (c5bVar != null) {
                                        c5bVar.n = true;
                                    }
                                    kj1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    kj1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    kj1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(v43.h).withEndAction(new pi1(kj1Var2, (byte) 5)).start();
                                    kj1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    kj1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: wi1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        kj1 kj1Var2 = kj1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    kj1Var2.l1 = q5b.f0(tL_payments_starsRevenueStats.top_hours_graph, xd6.M0(2131748148, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    kj1Var2.m1 = q5b.f0(statsGraph, xd6.M0(2131748147, null), 2, false);
                                    c5b c5bVar = kj1Var2.l1;
                                    if (c5bVar != null) {
                                        c5bVar.n = true;
                                    }
                                    kj1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    kj1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    kj1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(v43.h).withEndAction(new pi1(kj1Var2, (byte) 5)).start();
                                    kj1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    kj1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
