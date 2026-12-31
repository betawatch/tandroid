// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class tr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur8 b;

    public /* synthetic */ tr8(ur8 ur8Var, byte b) {
        this.a = b;
        this.b = ur8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ur8 ur8Var = this.b;
        switch (b) {
            case 0:
                ur8Var.r();
                break;
            case 1:
                ur8Var.m(0L);
                break;
            case 2:
                tr8 tr8Var = ur8Var.O;
                bof bofVar = ur8Var.e;
                if (bofVar != null && ur8Var.J != null) {
                    long S = bofVar.S();
                    if (ur8Var.getDuration() > 1) {
                        float duration = S / ur8Var.getDuration();
                        if (!ur8Var.J.s1) {
                            bbb bbbVar = ur8Var.d;
                            if ((duration < bbbVar.Z || duration > bbbVar.a0) && System.currentTimeMillis() - ur8Var.N > 500) {
                                ur8Var.N = System.currentTimeMillis();
                                bof bofVar2 = ur8Var.e;
                                S = (long) (ur8Var.d.Z * ur8Var.getDuration());
                                bofVar2.p0(S, false);
                                ur8Var.w(true);
                                ur8Var.y(true);
                                ur8Var.J.setProgress(ur8Var.e.S());
                            }
                        }
                        ur8Var.w(S < ur8Var.M);
                        ur8Var.y(S < ur8Var.M);
                        ur8Var.J.setProgress(ur8Var.e.S());
                    } else {
                        ur8Var.J.setProgress(ur8Var.e.S());
                    }
                    if (ur8Var.e.c0()) {
                        pm.r(tr8Var);
                        pm.i3(tr8Var, (long) (1000.0f / pm.r));
                    }
                    ur8Var.M = S;
                    break;
                }
                break;
            case 3:
                tr8 tr8Var2 = ur8Var.P;
                if (ur8Var.H != null && ur8Var.e == null && ur8Var.y == null && ur8Var.J != null && !ur8Var.i()) {
                    long S2 = ur8Var.H.S();
                    bbb bbbVar2 = ur8Var.d;
                    if (bbbVar2 != null) {
                        float f = S2;
                        float f2 = bbbVar2.E;
                        float f3 = bbbVar2.C;
                        if ((f < f2 * f3 || f > bbbVar2.F * f3) && System.currentTimeMillis() - ur8Var.N > 500) {
                            ur8Var.N = System.currentTimeMillis();
                            bof bofVar3 = ur8Var.H;
                            S2 = (long) (ur8Var.d.E * r3.C);
                            bofVar3.p0(S2, false);
                        }
                    }
                    ur8Var.J.setProgress(S2);
                    if (ur8Var.H.c0()) {
                        pm.r(tr8Var2);
                        pm.i3(tr8Var2, (long) (1000.0f / pm.r));
                        break;
                    }
                }
                break;
            case 4:
                tr8 tr8Var3 = ur8Var.Q;
                if (ur8Var.y != null && ur8Var.e == null && !ur8Var.i() && ur8Var.J != null) {
                    long S3 = ur8Var.y.S();
                    bbb bbbVar3 = ur8Var.d;
                    if (bbbVar3 != null) {
                        float f4 = S3;
                        float f5 = bbbVar3.s0;
                        float f6 = bbbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > bbbVar3.t0 * f6) && System.currentTimeMillis() - ur8Var.N > 500) {
                            ur8Var.N = System.currentTimeMillis();
                            bof bofVar4 = ur8Var.y;
                            S3 = (long) (ur8Var.d.s0 * r4.q0);
                            bofVar4.p0(S3, false);
                            ur8Var.w(true);
                        }
                    }
                    ur8Var.J.setProgress(S3);
                    if (ur8Var.y.c0()) {
                        pm.r(tr8Var3);
                        pm.i3(tr8Var3, (long) (1000.0f / pm.r));
                        break;
                    }
                }
                break;
            default:
                xlf xlfVar = ur8Var.n;
                if (xlfVar != null) {
                    ci4 ci4Var = xlfVar.b;
                    if (ci4Var != null) {
                        ci4Var.postRunnable(new ai4(ci4Var, b2));
                    }
                    xlfVar.a = null;
                    ur8Var.removeView(ur8Var.n);
                    ur8Var.n = null;
                    break;
                }
                break;
        }
    }
}
