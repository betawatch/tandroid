// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr8 b;

    public /* synthetic */ cr8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                dr8Var.r();
                break;
            case 1:
                dr8Var.m(0L);
                break;
            case 2:
                cr8 cr8Var = dr8Var.L;
                okc okcVar = dr8Var.e;
                if (okcVar != null && dr8Var.G != null) {
                    long S = okcVar.S();
                    if (dr8Var.getDuration() > 1) {
                        float duration = S / dr8Var.getDuration();
                        if (!dr8Var.G.n1) {
                            cdb cdbVar = dr8Var.d;
                            if ((duration < cdbVar.Z || duration > cdbVar.a0) && System.currentTimeMillis() - dr8Var.K > 500) {
                                dr8Var.K = System.currentTimeMillis();
                                okc okcVar2 = dr8Var.e;
                                S = (long) (dr8Var.d.Z * dr8Var.getDuration());
                                okcVar2.p0(S, false);
                                dr8Var.w(true);
                                dr8Var.y(true);
                                dr8Var.G.setProgress(dr8Var.e.S());
                            }
                        }
                        dr8Var.w(S < dr8Var.J);
                        dr8Var.y(S < dr8Var.J);
                        dr8Var.G.setProgress(dr8Var.e.S());
                    } else {
                        dr8Var.G.setProgress(dr8Var.e.S());
                    }
                    if (dr8Var.e.c0()) {
                        gl.r(cr8Var);
                        gl.e3(cr8Var, (long) (1000.0f / gl.r));
                    }
                    dr8Var.J = S;
                    break;
                }
                break;
            case 3:
                cr8 cr8Var2 = dr8Var.M;
                if (dr8Var.E != null && dr8Var.e == null && dr8Var.y == null && dr8Var.G != null && !dr8Var.i()) {
                    long S2 = dr8Var.E.S();
                    cdb cdbVar2 = dr8Var.d;
                    if (cdbVar2 != null) {
                        float f = S2;
                        float f2 = cdbVar2.E;
                        float f3 = cdbVar2.C;
                        if ((f < f2 * f3 || f > cdbVar2.F * f3) && System.currentTimeMillis() - dr8Var.K > 500) {
                            dr8Var.K = System.currentTimeMillis();
                            okc okcVar3 = dr8Var.E;
                            S2 = (long) (dr8Var.d.E * r3.C);
                            okcVar3.p0(S2, false);
                        }
                    }
                    dr8Var.G.setProgress(S2);
                    if (dr8Var.E.c0()) {
                        gl.r(cr8Var2);
                        gl.e3(cr8Var2, (long) (1000.0f / gl.r));
                        break;
                    }
                }
                break;
            case 4:
                cr8 cr8Var3 = dr8Var.N;
                if (dr8Var.y != null && dr8Var.e == null && !dr8Var.i() && dr8Var.G != null) {
                    long S3 = dr8Var.y.S();
                    cdb cdbVar3 = dr8Var.d;
                    if (cdbVar3 != null) {
                        float f4 = S3;
                        float f5 = cdbVar3.s0;
                        float f6 = cdbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > cdbVar3.t0 * f6) && System.currentTimeMillis() - dr8Var.K > 500) {
                            dr8Var.K = System.currentTimeMillis();
                            okc okcVar4 = dr8Var.y;
                            S3 = (long) (dr8Var.d.s0 * r4.q0);
                            okcVar4.p0(S3, false);
                            dr8Var.w(true);
                        }
                    }
                    dr8Var.G.setProgress(S3);
                    if (dr8Var.y.c0()) {
                        gl.r(cr8Var3);
                        gl.e3(cr8Var3, (long) (1000.0f / gl.r));
                        break;
                    }
                }
                break;
            default:
                ojc ojcVar = dr8Var.n;
                if (ojcVar != null) {
                    rh4 rh4Var = ojcVar.b;
                    if (rh4Var != null) {
                        rh4Var.postRunnable(new ph4(rh4Var, b2));
                    }
                    ojcVar.a = null;
                    dr8Var.removeView(dr8Var.n);
                    dr8Var.n = null;
                    break;
                }
                break;
        }
    }
}
