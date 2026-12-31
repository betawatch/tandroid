// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk1 b;

    public /* synthetic */ qj1(gk1 gk1Var, byte b) {
        this.a = b;
        this.b = gk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null) {
                    if (tLObject instanceof g8d) {
                        pm.h3(new mj1(gk1Var, (byte) 4));
                        gg7.w1(gk1Var.r0).d4((g8d) tLObject, false);
                        break;
                    }
                } else {
                    pm.h3(new sj1(jxbVar, (byte) 0));
                    break;
                }
                break;
            case 1:
                pm.h3(new Runnable() { // from class: rj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        gk1 gk1Var2 = gk1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof rrd) {
                                    rrd rrdVar = (rrd) tLObject2;
                                    gk1Var2.o1 = t4b.n0(rrdVar.top_hours_graph, rf6.M0(2131748003, null), 0, false);
                                    gzc gzcVar = rrdVar.revenue_graph;
                                    if (gzcVar != null) {
                                        gzcVar.rate = (float) (1.0E7d / rrdVar.usd_rate);
                                    }
                                    gk1Var2.p1 = t4b.n0(gzcVar, rf6.M0(2131748002, null), 2, false);
                                    g4b g4bVar = gk1Var2.o1;
                                    if (g4bVar != null) {
                                        g4bVar.n = true;
                                    }
                                    gk1Var2.j1 = rrdVar.usd_rate;
                                    gk1Var2.M(true, rrdVar.status);
                                    gk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(t43.h).withEndAction(new mj1(gk1Var2, (byte) 7)).start();
                                    gk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof rrd) {
                                    gk1Var2.E((rrd) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: rj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        gk1 gk1Var2 = gk1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof rrd) {
                                    rrd rrdVar = (rrd) tLObject2;
                                    gk1Var2.o1 = t4b.n0(rrdVar.top_hours_graph, rf6.M0(2131748003, null), 0, false);
                                    gzc gzcVar = rrdVar.revenue_graph;
                                    if (gzcVar != null) {
                                        gzcVar.rate = (float) (1.0E7d / rrdVar.usd_rate);
                                    }
                                    gk1Var2.p1 = t4b.n0(gzcVar, rf6.M0(2131748002, null), 2, false);
                                    g4b g4bVar = gk1Var2.o1;
                                    if (g4bVar != null) {
                                        g4bVar.n = true;
                                    }
                                    gk1Var2.j1 = rrdVar.usd_rate;
                                    gk1Var2.M(true, rrdVar.status);
                                    gk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(t43.h).withEndAction(new mj1(gk1Var2, (byte) 7)).start();
                                    gk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof rrd) {
                                    gk1Var2.E((rrd) tLObject2);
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
