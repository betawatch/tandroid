// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er8 b;

    public /* synthetic */ dr8(er8 er8Var, byte b) {
        this.a = b;
        this.b = er8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        er8 er8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                er8Var.r();
                break;
            case 1:
                er8Var.m(0L);
                break;
            case 2:
                dr8 dr8Var = er8Var.L;
                rkc rkcVar = er8Var.e;
                if (rkcVar != null && er8Var.G != null) {
                    long S = rkcVar.S();
                    if (er8Var.getDuration() > 1) {
                        float duration = S / er8Var.getDuration();
                        if (!er8Var.G.n1) {
                            ddb ddbVar = er8Var.d;
                            if ((duration < ddbVar.Z || duration > ddbVar.a0) && System.currentTimeMillis() - er8Var.K > 500) {
                                er8Var.K = System.currentTimeMillis();
                                rkc rkcVar2 = er8Var.e;
                                S = (long) (er8Var.d.Z * er8Var.getDuration());
                                rkcVar2.p0(S, false);
                                er8Var.w(true);
                                er8Var.y(true);
                                er8Var.G.setProgress(er8Var.e.S());
                            }
                        }
                        er8Var.w(S < er8Var.J);
                        er8Var.y(S < er8Var.J);
                        er8Var.G.setProgress(er8Var.e.S());
                    } else {
                        er8Var.G.setProgress(er8Var.e.S());
                    }
                    if (er8Var.e.c0()) {
                        gl.r(dr8Var);
                        gl.e3(dr8Var, (long) (1000.0f / gl.r));
                    }
                    er8Var.J = S;
                    break;
                }
                break;
            case 3:
                dr8 dr8Var2 = er8Var.M;
                if (er8Var.E != null && er8Var.e == null && er8Var.y == null && er8Var.G != null && !er8Var.i()) {
                    long S2 = er8Var.E.S();
                    ddb ddbVar2 = er8Var.d;
                    if (ddbVar2 != null) {
                        float f = S2;
                        float f2 = ddbVar2.E;
                        float f3 = ddbVar2.C;
                        if ((f < f2 * f3 || f > ddbVar2.F * f3) && System.currentTimeMillis() - er8Var.K > 500) {
                            er8Var.K = System.currentTimeMillis();
                            rkc rkcVar3 = er8Var.E;
                            S2 = (long) (er8Var.d.E * r3.C);
                            rkcVar3.p0(S2, false);
                        }
                    }
                    er8Var.G.setProgress(S2);
                    if (er8Var.E.c0()) {
                        gl.r(dr8Var2);
                        gl.e3(dr8Var2, (long) (1000.0f / gl.r));
                        break;
                    }
                }
                break;
            case 4:
                dr8 dr8Var3 = er8Var.N;
                if (er8Var.y != null && er8Var.e == null && !er8Var.i() && er8Var.G != null) {
                    long S3 = er8Var.y.S();
                    ddb ddbVar3 = er8Var.d;
                    if (ddbVar3 != null) {
                        float f4 = S3;
                        float f5 = ddbVar3.s0;
                        float f6 = ddbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > ddbVar3.t0 * f6) && System.currentTimeMillis() - er8Var.K > 500) {
                            er8Var.K = System.currentTimeMillis();
                            rkc rkcVar4 = er8Var.y;
                            S3 = (long) (er8Var.d.s0 * r4.q0);
                            rkcVar4.p0(S3, false);
                            er8Var.w(true);
                        }
                    }
                    er8Var.G.setProgress(S3);
                    if (er8Var.y.c0()) {
                        gl.r(dr8Var3);
                        gl.e3(dr8Var3, (long) (1000.0f / gl.r));
                        break;
                    }
                }
                break;
            default:
                rjc rjcVar = er8Var.n;
                if (rjcVar != null) {
                    qh4 qh4Var = rjcVar.b;
                    if (qh4Var != null) {
                        qh4Var.postRunnable(new oh4(qh4Var, b2));
                    }
                    rjcVar.a = null;
                    er8Var.removeView(er8Var.n);
                    er8Var.n = null;
                    break;
                }
                break;
        }
    }
}
