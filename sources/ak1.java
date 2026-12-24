// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk1 b;

    public /* synthetic */ ak1(sk1 sk1Var, byte b) {
        this.a = b;
        this.b = sk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        bm.g3(new wj1(sk1Var, (byte) 3));
                        pk7.u1(sk1Var.o0).b4((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    bm.g3(new ck1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                bm.g3(new Runnable() { // from class: dk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        sk1 sk1Var2 = sk1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    sk1Var2.l1 = pdb.g0(tL_payments_starsRevenueStats.top_hours_graph, wi6.M0(2131748064, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    sk1Var2.m1 = pdb.g0(statsGraph, wi6.M0(2131748063, null), 2, false);
                                    bdb bdbVar = sk1Var2.l1;
                                    if (bdbVar != null) {
                                        bdbVar.n = true;
                                    }
                                    sk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    sk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    sk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(a73.h).withEndAction(new wj1(sk1Var2, (byte) 5)).start();
                                    sk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    sk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: dk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        sk1 sk1Var2 = sk1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    sk1Var2.l1 = pdb.g0(tL_payments_starsRevenueStats.top_hours_graph, wi6.M0(2131748064, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    sk1Var2.m1 = pdb.g0(statsGraph, wi6.M0(2131748063, null), 2, false);
                                    bdb bdbVar = sk1Var2.l1;
                                    if (bdbVar != null) {
                                        bdbVar.n = true;
                                    }
                                    sk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    sk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    sk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(a73.h).withEndAction(new wj1(sk1Var2, (byte) 5)).start();
                                    sk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    sk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
