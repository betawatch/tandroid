// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx8 b;

    public /* synthetic */ bx8(cx8 cx8Var, byte b) {
        this.a = b;
        this.b = cx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        cx8 cx8Var = this.b;
        switch (b) {
            case 0:
                cx8Var.r();
                break;
            case 1:
                cx8Var.m(0L);
                break;
            case 2:
                bx8 bx8Var = cx8Var.L;
                ctc ctcVar = cx8Var.e;
                if (ctcVar != null && cx8Var.G != null) {
                    long S = ctcVar.S();
                    if (cx8Var.getDuration() > 1) {
                        float duration = S / cx8Var.getDuration();
                        if (!cx8Var.G.p1) {
                            hkb hkbVar = cx8Var.d;
                            if ((duration < hkbVar.Z || duration > hkbVar.a0) && System.currentTimeMillis() - cx8Var.K > 500) {
                                cx8Var.K = System.currentTimeMillis();
                                ctc ctcVar2 = cx8Var.e;
                                S = (long) (cx8Var.d.Z * cx8Var.getDuration());
                                ctcVar2.p0(S, false);
                                cx8Var.w(true);
                                cx8Var.y(true);
                                cx8Var.G.setProgress(cx8Var.e.S());
                            }
                        }
                        cx8Var.w(S < cx8Var.J);
                        cx8Var.y(S < cx8Var.J);
                        cx8Var.G.setProgress(cx8Var.e.S());
                    } else {
                        cx8Var.G.setProgress(cx8Var.e.S());
                    }
                    if (cx8Var.e.c0()) {
                        bm.r(bx8Var);
                        bm.h3(bx8Var, (long) (1000.0f / bm.r));
                    }
                    cx8Var.J = S;
                    break;
                }
                break;
            case 3:
                bx8 bx8Var2 = cx8Var.M;
                if (cx8Var.E != null && cx8Var.e == null && cx8Var.y == null && cx8Var.G != null && !cx8Var.i()) {
                    long S2 = cx8Var.E.S();
                    hkb hkbVar2 = cx8Var.d;
                    if (hkbVar2 != null) {
                        float f = S2;
                        float f2 = hkbVar2.E;
                        float f3 = hkbVar2.C;
                        if ((f < f2 * f3 || f > hkbVar2.F * f3) && System.currentTimeMillis() - cx8Var.K > 500) {
                            cx8Var.K = System.currentTimeMillis();
                            ctc ctcVar3 = cx8Var.E;
                            S2 = (long) (cx8Var.d.E * r3.C);
                            ctcVar3.p0(S2, false);
                        }
                    }
                    cx8Var.G.setProgress(S2);
                    if (cx8Var.E.c0()) {
                        bm.r(bx8Var2);
                        bm.h3(bx8Var2, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            case 4:
                bx8 bx8Var3 = cx8Var.N;
                if (cx8Var.y != null && cx8Var.e == null && !cx8Var.i() && cx8Var.G != null) {
                    long S3 = cx8Var.y.S();
                    hkb hkbVar3 = cx8Var.d;
                    if (hkbVar3 != null) {
                        float f4 = S3;
                        float f5 = hkbVar3.s0;
                        float f6 = hkbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > hkbVar3.t0 * f6) && System.currentTimeMillis() - cx8Var.K > 500) {
                            cx8Var.K = System.currentTimeMillis();
                            ctc ctcVar4 = cx8Var.y;
                            S3 = (long) (cx8Var.d.s0 * r4.q0);
                            ctcVar4.p0(S3, false);
                            cx8Var.w(true);
                        }
                    }
                    cx8Var.G.setProgress(S3);
                    if (cx8Var.y.c0()) {
                        bm.r(bx8Var3);
                        bm.h3(bx8Var3, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            default:
                bsc bscVar = cx8Var.n;
                if (bscVar != null) {
                    oj4 oj4Var = bscVar.b;
                    if (oj4Var != null) {
                        oj4Var.postRunnable(new mj4(oj4Var, b2));
                    }
                    bscVar.a = null;
                    cx8Var.removeView(cx8Var.n);
                    cx8Var.n = null;
                    break;
                }
                break;
        }
    }
}
