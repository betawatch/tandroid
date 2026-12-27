// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im1 b;

    public /* synthetic */ rl1(im1 im1Var, byte b) {
        this.a = b;
        this.b = im1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final im1 im1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        an.h3(new nl1(im1Var, (byte) 3));
                        wp7.w1(im1Var.r0).f4((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    an.h3(new tl1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                an.h3(new Runnable() { // from class: ul1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        im1 im1Var2 = im1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    im1Var2.o1 = fkb.o0(tL_payments_starsRevenueStats.top_hours_graph, oo6.M0(2131748036, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    im1Var2.p1 = fkb.o0(statsGraph, oo6.M0(2131748035, null), 2, false);
                                    sjb sjbVar = im1Var2.o1;
                                    if (sjbVar != null) {
                                        sjbVar.n = true;
                                    }
                                    im1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    im1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    im1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(c93.h).withEndAction(new nl1(im1Var2, (byte) 5)).start();
                                    im1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    im1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: ul1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        im1 im1Var2 = im1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    im1Var2.o1 = fkb.o0(tL_payments_starsRevenueStats.top_hours_graph, oo6.M0(2131748036, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    im1Var2.p1 = fkb.o0(statsGraph, oo6.M0(2131748035, null), 2, false);
                                    sjb sjbVar = im1Var2.o1;
                                    if (sjbVar != null) {
                                        sjbVar.n = true;
                                    }
                                    im1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    im1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    im1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(c93.h).withEndAction(new nl1(im1Var2, (byte) 5)).start();
                                    im1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    im1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
