// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr8 b;

    public /* synthetic */ rr8(sr8 sr8Var, byte b) {
        this.a = b;
        this.b = sr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        sr8 sr8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                sr8Var.r();
                break;
            case 1:
                sr8Var.m(0L);
                break;
            case 2:
                rr8 rr8Var = sr8Var.L;
                llc llcVar = sr8Var.e;
                if (llcVar != null && sr8Var.G != null) {
                    long S = llcVar.S();
                    if (sr8Var.getDuration() > 1) {
                        float duration = S / sr8Var.getDuration();
                        if (!sr8Var.G.n1) {
                            vdb vdbVar = sr8Var.d;
                            if ((duration < vdbVar.Z || duration > vdbVar.a0) && System.currentTimeMillis() - sr8Var.K > 500) {
                                sr8Var.K = System.currentTimeMillis();
                                llc llcVar2 = sr8Var.e;
                                S = (long) (sr8Var.d.Z * sr8Var.getDuration());
                                llcVar2.p0(S, false);
                                sr8Var.w(true);
                                sr8Var.y(true);
                                sr8Var.G.setProgress(sr8Var.e.S());
                            }
                        }
                        sr8Var.w(S < sr8Var.J);
                        sr8Var.y(S < sr8Var.J);
                        sr8Var.G.setProgress(sr8Var.e.S());
                    } else {
                        sr8Var.G.setProgress(sr8Var.e.S());
                    }
                    if (sr8Var.e.c0()) {
                        ol.r(rr8Var);
                        ol.e3(rr8Var, (long) (1000.0f / ol.r));
                    }
                    sr8Var.J = S;
                    break;
                }
                break;
            case 3:
                rr8 rr8Var2 = sr8Var.M;
                if (sr8Var.E != null && sr8Var.e == null && sr8Var.y == null && sr8Var.G != null && !sr8Var.i()) {
                    long S2 = sr8Var.E.S();
                    vdb vdbVar2 = sr8Var.d;
                    if (vdbVar2 != null) {
                        float f = S2;
                        float f2 = vdbVar2.E;
                        float f3 = vdbVar2.C;
                        if ((f < f2 * f3 || f > vdbVar2.F * f3) && System.currentTimeMillis() - sr8Var.K > 500) {
                            sr8Var.K = System.currentTimeMillis();
                            llc llcVar3 = sr8Var.E;
                            S2 = (long) (sr8Var.d.E * r3.C);
                            llcVar3.p0(S2, false);
                        }
                    }
                    sr8Var.G.setProgress(S2);
                    if (sr8Var.E.c0()) {
                        ol.r(rr8Var2);
                        ol.e3(rr8Var2, (long) (1000.0f / ol.r));
                        break;
                    }
                }
                break;
            case 4:
                rr8 rr8Var3 = sr8Var.N;
                if (sr8Var.y != null && sr8Var.e == null && !sr8Var.i() && sr8Var.G != null) {
                    long S3 = sr8Var.y.S();
                    vdb vdbVar3 = sr8Var.d;
                    if (vdbVar3 != null) {
                        float f4 = S3;
                        float f5 = vdbVar3.s0;
                        float f6 = vdbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > vdbVar3.t0 * f6) && System.currentTimeMillis() - sr8Var.K > 500) {
                            sr8Var.K = System.currentTimeMillis();
                            llc llcVar4 = sr8Var.y;
                            S3 = (long) (sr8Var.d.s0 * r4.q0);
                            llcVar4.p0(S3, false);
                            sr8Var.w(true);
                        }
                    }
                    sr8Var.G.setProgress(S3);
                    if (sr8Var.y.c0()) {
                        ol.r(rr8Var3);
                        ol.e3(rr8Var3, (long) (1000.0f / ol.r));
                        break;
                    }
                }
                break;
            default:
                kkc kkcVar = sr8Var.n;
                if (kkcVar != null) {
                    li4 li4Var = kkcVar.b;
                    if (li4Var != null) {
                        li4Var.postRunnable(new ji4(li4Var, b2));
                    }
                    kkcVar.a = null;
                    sr8Var.removeView(sr8Var.n);
                    sr8Var.n = null;
                    break;
                }
                break;
        }
    }
}
