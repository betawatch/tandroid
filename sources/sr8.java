// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr8 b;

    public /* synthetic */ sr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                tr8Var.r();
                break;
            case 1:
                tr8Var.m(0L);
                break;
            case 2:
                sr8 sr8Var = tr8Var.L;
                mlc mlcVar = tr8Var.e;
                if (mlcVar != null && tr8Var.G != null) {
                    long S = mlcVar.S();
                    if (tr8Var.getDuration() > 1) {
                        float duration = S / tr8Var.getDuration();
                        if (!tr8Var.G.n1) {
                            wdb wdbVar = tr8Var.d;
                            if ((duration < wdbVar.Z || duration > wdbVar.a0) && System.currentTimeMillis() - tr8Var.K > 500) {
                                tr8Var.K = System.currentTimeMillis();
                                mlc mlcVar2 = tr8Var.e;
                                S = (long) (tr8Var.d.Z * tr8Var.getDuration());
                                mlcVar2.p0(S, false);
                                tr8Var.w(true);
                                tr8Var.y(true);
                                tr8Var.G.setProgress(tr8Var.e.S());
                            }
                        }
                        tr8Var.w(S < tr8Var.J);
                        tr8Var.y(S < tr8Var.J);
                        tr8Var.G.setProgress(tr8Var.e.S());
                    } else {
                        tr8Var.G.setProgress(tr8Var.e.S());
                    }
                    if (tr8Var.e.c0()) {
                        ol.r(sr8Var);
                        ol.e3(sr8Var, (long) (1000.0f / ol.r));
                    }
                    tr8Var.J = S;
                    break;
                }
                break;
            case 3:
                sr8 sr8Var2 = tr8Var.M;
                if (tr8Var.E != null && tr8Var.e == null && tr8Var.y == null && tr8Var.G != null && !tr8Var.i()) {
                    long S2 = tr8Var.E.S();
                    wdb wdbVar2 = tr8Var.d;
                    if (wdbVar2 != null) {
                        float f = S2;
                        float f2 = wdbVar2.E;
                        float f3 = wdbVar2.C;
                        if ((f < f2 * f3 || f > wdbVar2.F * f3) && System.currentTimeMillis() - tr8Var.K > 500) {
                            tr8Var.K = System.currentTimeMillis();
                            mlc mlcVar3 = tr8Var.E;
                            S2 = (long) (tr8Var.d.E * r3.C);
                            mlcVar3.p0(S2, false);
                        }
                    }
                    tr8Var.G.setProgress(S2);
                    if (tr8Var.E.c0()) {
                        ol.r(sr8Var2);
                        ol.e3(sr8Var2, (long) (1000.0f / ol.r));
                        break;
                    }
                }
                break;
            case 4:
                sr8 sr8Var3 = tr8Var.N;
                if (tr8Var.y != null && tr8Var.e == null && !tr8Var.i() && tr8Var.G != null) {
                    long S3 = tr8Var.y.S();
                    wdb wdbVar3 = tr8Var.d;
                    if (wdbVar3 != null) {
                        float f4 = S3;
                        float f5 = wdbVar3.s0;
                        float f6 = wdbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > wdbVar3.t0 * f6) && System.currentTimeMillis() - tr8Var.K > 500) {
                            tr8Var.K = System.currentTimeMillis();
                            mlc mlcVar4 = tr8Var.y;
                            S3 = (long) (tr8Var.d.s0 * r4.q0);
                            mlcVar4.p0(S3, false);
                            tr8Var.w(true);
                        }
                    }
                    tr8Var.G.setProgress(S3);
                    if (tr8Var.y.c0()) {
                        ol.r(sr8Var3);
                        ol.e3(sr8Var3, (long) (1000.0f / ol.r));
                        break;
                    }
                }
                break;
            default:
                lkc lkcVar = tr8Var.n;
                if (lkcVar != null) {
                    mi4 mi4Var = lkcVar.b;
                    if (mi4Var != null) {
                        mi4Var.postRunnable(new ki4(mi4Var, b2));
                    }
                    lkcVar.a = null;
                    tr8Var.removeView(tr8Var.n);
                    tr8Var.n = null;
                    break;
                }
                break;
        }
    }
}
