// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f29 b;

    public /* synthetic */ d29(f29 f29Var, byte b) {
        this.a = b;
        this.b = f29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        f29 f29Var = this.b;
        switch (b) {
            case 0:
                f29Var.r();
                break;
            case 1:
                f29Var.m(0L);
                break;
            case 2:
                d29 d29Var = f29Var.O;
                b0d b0dVar = f29Var.e;
                if (b0dVar != null && f29Var.J != null) {
                    long S = b0dVar.S();
                    if (f29Var.getDuration() > 1) {
                        float duration = S / f29Var.getDuration();
                        if (!f29Var.J.q1) {
                            aqb aqbVar = f29Var.d;
                            if ((duration < aqbVar.Z || duration > aqbVar.a0) && System.currentTimeMillis() - f29Var.N > 500) {
                                f29Var.N = System.currentTimeMillis();
                                b0d b0dVar2 = f29Var.e;
                                S = (long) (f29Var.d.Z * f29Var.getDuration());
                                b0dVar2.p0(S, false);
                                f29Var.w(true);
                                f29Var.y(true);
                                f29Var.J.setProgress(f29Var.e.S());
                            }
                        }
                        f29Var.w(S < f29Var.M);
                        f29Var.y(S < f29Var.M);
                        f29Var.J.setProgress(f29Var.e.S());
                    } else {
                        f29Var.J.setProgress(f29Var.e.S());
                    }
                    if (f29Var.e.c0()) {
                        cm.r(d29Var);
                        cm.g3(d29Var, (long) (1000.0f / cm.r));
                    }
                    f29Var.M = S;
                    break;
                }
                break;
            case 3:
                d29 d29Var2 = f29Var.P;
                if (f29Var.H != null && f29Var.e == null && f29Var.y == null && f29Var.J != null && !f29Var.i()) {
                    long S2 = f29Var.H.S();
                    aqb aqbVar2 = f29Var.d;
                    if (aqbVar2 != null) {
                        float f = S2;
                        float f2 = aqbVar2.E;
                        float f3 = aqbVar2.C;
                        if ((f < f2 * f3 || f > aqbVar2.F * f3) && System.currentTimeMillis() - f29Var.N > 500) {
                            f29Var.N = System.currentTimeMillis();
                            b0d b0dVar3 = f29Var.H;
                            S2 = (long) (f29Var.d.E * r3.C);
                            b0dVar3.p0(S2, false);
                        }
                    }
                    f29Var.J.setProgress(S2);
                    if (f29Var.H.c0()) {
                        cm.r(d29Var2);
                        cm.g3(d29Var2, (long) (1000.0f / cm.r));
                        break;
                    }
                }
                break;
            case 4:
                d29 d29Var3 = f29Var.Q;
                if (f29Var.y != null && f29Var.e == null && !f29Var.i() && f29Var.J != null) {
                    long S3 = f29Var.y.S();
                    aqb aqbVar3 = f29Var.d;
                    if (aqbVar3 != null) {
                        float f4 = S3;
                        float f5 = aqbVar3.s0;
                        float f6 = aqbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > aqbVar3.t0 * f6) && System.currentTimeMillis() - f29Var.N > 500) {
                            f29Var.N = System.currentTimeMillis();
                            b0d b0dVar4 = f29Var.y;
                            S3 = (long) (f29Var.d.s0 * r4.q0);
                            b0dVar4.p0(S3, false);
                            f29Var.w(true);
                        }
                    }
                    f29Var.J.setProgress(S3);
                    if (f29Var.y.c0()) {
                        cm.r(d29Var3);
                        cm.g3(d29Var3, (long) (1000.0f / cm.r));
                        break;
                    }
                }
                break;
            default:
                xxc xxcVar = f29Var.n;
                if (xxcVar != null) {
                    gn4 gn4Var = xxcVar.b;
                    if (gn4Var != null) {
                        gn4Var.postRunnable(new en4(gn4Var, b2));
                    }
                    xxcVar.a = null;
                    f29Var.removeView(f29Var.n);
                    f29Var.n = null;
                    break;
                }
                break;
        }
    }
}
