// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;

    public /* synthetic */ rj1(jk1 jk1Var, byte b) {
        this.a = b;
        this.b = jk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        hm.c3(new nj1(jk1Var, (byte) 3));
                        ye7.t1(jk1Var.o0).Z3((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    hm.c3(new tj1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                hm.c3(new Runnable() { // from class: uj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jk1 jk1Var2 = jk1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    jk1Var2.l1 = q4b.g0(tL_payments_starsRevenueStats.top_hours_graph, nd6.M0(2131748124, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    jk1Var2.m1 = q4b.g0(statsGraph, nd6.M0(2131748123, null), 2, false);
                                    c4b c4bVar = jk1Var2.l1;
                                    if (c4bVar != null) {
                                        c4bVar.n = true;
                                    }
                                    jk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    jk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    jk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(r53.h).withEndAction(new nj1(jk1Var2, (byte) 5)).start();
                                    jk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    jk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: uj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jk1 jk1Var2 = jk1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    jk1Var2.l1 = q4b.g0(tL_payments_starsRevenueStats.top_hours_graph, nd6.M0(2131748124, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    jk1Var2.m1 = q4b.g0(statsGraph, nd6.M0(2131748123, null), 2, false);
                                    c4b c4bVar = jk1Var2.l1;
                                    if (c4bVar != null) {
                                        c4bVar.n = true;
                                    }
                                    jk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    jk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    jk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(r53.h).withEndAction(new nj1(jk1Var2, (byte) 5)).start();
                                    jk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    jk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
