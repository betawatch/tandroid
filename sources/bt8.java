// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt8 b;

    public /* synthetic */ bt8(dt8 dt8Var, byte b) {
        this.a = b;
        this.b = dt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        dt8 dt8Var = this.b;
        switch (b) {
            case 0:
                dt8Var.r();
                break;
            case 1:
                dt8Var.m(0L);
                break;
            case 2:
                bt8 bt8Var = dt8Var.L;
                bnc bncVar = dt8Var.e;
                if (bncVar != null && dt8Var.G != null) {
                    long S = bncVar.S();
                    if (dt8Var.getDuration() > 1) {
                        float duration = S / dt8Var.getDuration();
                        if (!dt8Var.G.n1) {
                            lfb lfbVar = dt8Var.d;
                            if ((duration < lfbVar.Z || duration > lfbVar.a0) && System.currentTimeMillis() - dt8Var.K > 500) {
                                dt8Var.K = System.currentTimeMillis();
                                bnc bncVar2 = dt8Var.e;
                                S = (long) (dt8Var.d.Z * dt8Var.getDuration());
                                bncVar2.p0(S, false);
                                dt8Var.w(true);
                                dt8Var.y(true);
                                dt8Var.G.setProgress(dt8Var.e.S());
                            }
                        }
                        dt8Var.w(S < dt8Var.J);
                        dt8Var.y(S < dt8Var.J);
                        dt8Var.G.setProgress(dt8Var.e.S());
                    } else {
                        dt8Var.G.setProgress(dt8Var.e.S());
                    }
                    if (dt8Var.e.c0()) {
                        pl.r(bt8Var);
                        pl.f3(bt8Var, (long) (1000.0f / pl.r));
                    }
                    dt8Var.J = S;
                    break;
                }
                break;
            case 3:
                bt8 bt8Var2 = dt8Var.M;
                if (dt8Var.E != null && dt8Var.e == null && dt8Var.y == null && dt8Var.G != null && !dt8Var.i()) {
                    long S2 = dt8Var.E.S();
                    lfb lfbVar2 = dt8Var.d;
                    if (lfbVar2 != null) {
                        float f = S2;
                        float f2 = lfbVar2.E;
                        float f3 = lfbVar2.C;
                        if ((f < f2 * f3 || f > lfbVar2.F * f3) && System.currentTimeMillis() - dt8Var.K > 500) {
                            dt8Var.K = System.currentTimeMillis();
                            bnc bncVar3 = dt8Var.E;
                            S2 = (long) (dt8Var.d.E * r3.C);
                            bncVar3.p0(S2, false);
                        }
                    }
                    dt8Var.G.setProgress(S2);
                    if (dt8Var.E.c0()) {
                        pl.r(bt8Var2);
                        pl.f3(bt8Var2, (long) (1000.0f / pl.r));
                        break;
                    }
                }
                break;
            case 4:
                bt8 bt8Var3 = dt8Var.N;
                if (dt8Var.y != null && dt8Var.e == null && !dt8Var.i() && dt8Var.G != null) {
                    long S3 = dt8Var.y.S();
                    lfb lfbVar3 = dt8Var.d;
                    if (lfbVar3 != null) {
                        float f4 = S3;
                        float f5 = lfbVar3.s0;
                        float f6 = lfbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > lfbVar3.t0 * f6) && System.currentTimeMillis() - dt8Var.K > 500) {
                            dt8Var.K = System.currentTimeMillis();
                            bnc bncVar4 = dt8Var.y;
                            S3 = (long) (dt8Var.d.s0 * r4.q0);
                            bncVar4.p0(S3, false);
                            dt8Var.w(true);
                        }
                    }
                    dt8Var.G.setProgress(S3);
                    if (dt8Var.y.c0()) {
                        pl.r(bt8Var3);
                        pl.f3(bt8Var3, (long) (1000.0f / pl.r));
                        break;
                    }
                }
                break;
            default:
                amc amcVar = dt8Var.n;
                if (amcVar != null) {
                    vi4 vi4Var = amcVar.b;
                    if (vi4Var != null) {
                        vi4Var.postRunnable(new ti4(vi4Var, b2));
                    }
                    amcVar.a = null;
                    dt8Var.removeView(dt8Var.n);
                    dt8Var.n = null;
                    break;
                }
                break;
        }
    }
}
