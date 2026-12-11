// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu8 b;

    public /* synthetic */ eu8(gu8 gu8Var, byte b) {
        this.a = b;
        this.b = gu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        gu8 gu8Var = this.b;
        switch (b) {
            case 0:
                gu8Var.r();
                break;
            case 1:
                gu8Var.m(0L);
                break;
            case 2:
                eu8 eu8Var = gu8Var.L;
                tnc tncVar = gu8Var.e;
                if (tncVar != null && gu8Var.G != null) {
                    long S = tncVar.S();
                    if (gu8Var.getDuration() > 1) {
                        float duration = S / gu8Var.getDuration();
                        if (!gu8Var.G.n1) {
                            kgb kgbVar = gu8Var.d;
                            if ((duration < kgbVar.Z || duration > kgbVar.a0) && System.currentTimeMillis() - gu8Var.K > 500) {
                                gu8Var.K = System.currentTimeMillis();
                                tnc tncVar2 = gu8Var.e;
                                S = (long) (gu8Var.d.Z * gu8Var.getDuration());
                                tncVar2.p0(S, false);
                                gu8Var.w(true);
                                gu8Var.y(true);
                                gu8Var.G.setProgress(gu8Var.e.S());
                            }
                        }
                        gu8Var.w(S < gu8Var.J);
                        gu8Var.y(S < gu8Var.J);
                        gu8Var.G.setProgress(gu8Var.e.S());
                    } else {
                        gu8Var.G.setProgress(gu8Var.e.S());
                    }
                    if (gu8Var.e.c0()) {
                        am.r(eu8Var);
                        am.g3(eu8Var, (long) (1000.0f / am.r));
                    }
                    gu8Var.J = S;
                    break;
                }
                break;
            case 3:
                eu8 eu8Var2 = gu8Var.M;
                if (gu8Var.E != null && gu8Var.e == null && gu8Var.y == null && gu8Var.G != null && !gu8Var.i()) {
                    long S2 = gu8Var.E.S();
                    kgb kgbVar2 = gu8Var.d;
                    if (kgbVar2 != null) {
                        float f = S2;
                        float f2 = kgbVar2.E;
                        float f3 = kgbVar2.C;
                        if ((f < f2 * f3 || f > kgbVar2.F * f3) && System.currentTimeMillis() - gu8Var.K > 500) {
                            gu8Var.K = System.currentTimeMillis();
                            tnc tncVar3 = gu8Var.E;
                            S2 = (long) (gu8Var.d.E * r3.C);
                            tncVar3.p0(S2, false);
                        }
                    }
                    gu8Var.G.setProgress(S2);
                    if (gu8Var.E.c0()) {
                        am.r(eu8Var2);
                        am.g3(eu8Var2, (long) (1000.0f / am.r));
                        break;
                    }
                }
                break;
            case 4:
                eu8 eu8Var3 = gu8Var.N;
                if (gu8Var.y != null && gu8Var.e == null && !gu8Var.i() && gu8Var.G != null) {
                    long S3 = gu8Var.y.S();
                    kgb kgbVar3 = gu8Var.d;
                    if (kgbVar3 != null) {
                        float f4 = S3;
                        float f5 = kgbVar3.s0;
                        float f6 = kgbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > kgbVar3.t0 * f6) && System.currentTimeMillis() - gu8Var.K > 500) {
                            gu8Var.K = System.currentTimeMillis();
                            tnc tncVar4 = gu8Var.y;
                            S3 = (long) (gu8Var.d.s0 * r4.q0);
                            tncVar4.p0(S3, false);
                            gu8Var.w(true);
                        }
                    }
                    gu8Var.G.setProgress(S3);
                    if (gu8Var.y.c0()) {
                        am.r(eu8Var3);
                        am.g3(eu8Var3, (long) (1000.0f / am.r));
                        break;
                    }
                }
                break;
            default:
                smc smcVar = gu8Var.n;
                if (smcVar != null) {
                    cj4 cj4Var = smcVar.b;
                    if (cj4Var != null) {
                        cj4Var.postRunnable(new aj4(cj4Var, b2));
                    }
                    smcVar.a = null;
                    gu8Var.removeView(gu8Var.n);
                    gu8Var.n = null;
                    break;
                }
                break;
        }
    }
}
