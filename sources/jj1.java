// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj1 b;

    public /* synthetic */ jj1(zj1 zj1Var, byte b) {
        this.a = b;
        this.b = zj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final zj1 zj1Var = this.b;
        switch (b) {
            case 0:
                if (bvbVar == null) {
                    if (tLObject instanceof k8d) {
                        pm.h3(new fj1(zj1Var, (byte) 4));
                        rd7.w1(zj1Var.r0).d4((k8d) tLObject, false);
                        break;
                    }
                } else {
                    pm.h3(new lj1(bvbVar, (byte) 0));
                    break;
                }
                break;
            case 1:
                pm.h3(new Runnable() { // from class: kj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        zj1 zj1Var2 = zj1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof wrd) {
                                    wrd wrdVar = (wrd) tLObject2;
                                    zj1Var2.o1 = tza.m0(wrdVar.top_hours_graph, md6.M0(2131748003, null), 0, false);
                                    jzc jzcVar = wrdVar.revenue_graph;
                                    if (jzcVar != null) {
                                        jzcVar.rate = (float) (1.0E7d / wrdVar.usd_rate);
                                    }
                                    zj1Var2.p1 = tza.m0(jzcVar, md6.M0(2131748002, null), 2, false);
                                    hza hzaVar = zj1Var2.o1;
                                    if (hzaVar != null) {
                                        hzaVar.n = true;
                                    }
                                    zj1Var2.j1 = wrdVar.usd_rate;
                                    zj1Var2.M(true, wrdVar.status);
                                    zj1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(q33.h).withEndAction(new fj1(zj1Var2, (byte) 7)).start();
                                    zj1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof wrd) {
                                    zj1Var2.E((wrd) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: kj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        zj1 zj1Var2 = zj1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof wrd) {
                                    wrd wrdVar = (wrd) tLObject2;
                                    zj1Var2.o1 = tza.m0(wrdVar.top_hours_graph, md6.M0(2131748003, null), 0, false);
                                    jzc jzcVar = wrdVar.revenue_graph;
                                    if (jzcVar != null) {
                                        jzcVar.rate = (float) (1.0E7d / wrdVar.usd_rate);
                                    }
                                    zj1Var2.p1 = tza.m0(jzcVar, md6.M0(2131748002, null), 2, false);
                                    hza hzaVar = zj1Var2.o1;
                                    if (hzaVar != null) {
                                        hzaVar.n = true;
                                    }
                                    zj1Var2.j1 = wrdVar.usd_rate;
                                    zj1Var2.M(true, wrdVar.status);
                                    zj1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(q33.h).withEndAction(new fj1(zj1Var2, (byte) 7)).start();
                                    zj1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof wrd) {
                                    zj1Var2.E((wrd) tLObject2);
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
