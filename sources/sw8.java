// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw8 b;

    public /* synthetic */ sw8(tw8 tw8Var, byte b) {
        this.a = b;
        this.b = tw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        tw8 tw8Var = this.b;
        switch (b) {
            case 0:
                tw8Var.r();
                break;
            case 1:
                tw8Var.m(0L);
                break;
            case 2:
                sw8 sw8Var = tw8Var.O;
                yff yffVar = tw8Var.e;
                if (yffVar != null && tw8Var.J != null) {
                    long S = yffVar.S();
                    if (tw8Var.getDuration() > 1) {
                        float duration = S / tw8Var.getDuration();
                        if (!tw8Var.J.s1) {
                            fib fibVar = tw8Var.d;
                            if ((duration < fibVar.Z || duration > fibVar.a0) && System.currentTimeMillis() - tw8Var.N > 500) {
                                tw8Var.N = System.currentTimeMillis();
                                yff yffVar2 = tw8Var.e;
                                S = (long) (tw8Var.d.Z * tw8Var.getDuration());
                                yffVar2.p0(S, false);
                                tw8Var.w(true);
                                tw8Var.y(true);
                                tw8Var.J.setProgress(tw8Var.e.S());
                            }
                        }
                        tw8Var.w(S < tw8Var.M);
                        tw8Var.y(S < tw8Var.M);
                        tw8Var.J.setProgress(tw8Var.e.S());
                    } else {
                        tw8Var.J.setProgress(tw8Var.e.S());
                    }
                    if (tw8Var.e.c0()) {
                        nm.r(sw8Var);
                        nm.i3(sw8Var, (long) (1000.0f / nm.r));
                    }
                    tw8Var.M = S;
                    break;
                }
                break;
            case 3:
                sw8 sw8Var2 = tw8Var.P;
                if (tw8Var.H != null && tw8Var.e == null && tw8Var.y == null && tw8Var.J != null && !tw8Var.i()) {
                    long S2 = tw8Var.H.S();
                    fib fibVar2 = tw8Var.d;
                    if (fibVar2 != null) {
                        float f = S2;
                        float f2 = fibVar2.E;
                        float f3 = fibVar2.C;
                        if ((f < f2 * f3 || f > fibVar2.F * f3) && System.currentTimeMillis() - tw8Var.N > 500) {
                            tw8Var.N = System.currentTimeMillis();
                            yff yffVar3 = tw8Var.H;
                            S2 = (long) (tw8Var.d.E * r3.C);
                            yffVar3.p0(S2, false);
                        }
                    }
                    tw8Var.J.setProgress(S2);
                    if (tw8Var.H.c0()) {
                        nm.r(sw8Var2);
                        nm.i3(sw8Var2, (long) (1000.0f / nm.r));
                        break;
                    }
                }
                break;
            case 4:
                sw8 sw8Var3 = tw8Var.Q;
                if (tw8Var.y != null && tw8Var.e == null && !tw8Var.i() && tw8Var.J != null) {
                    long S3 = tw8Var.y.S();
                    fib fibVar3 = tw8Var.d;
                    if (fibVar3 != null) {
                        float f4 = S3;
                        float f5 = fibVar3.s0;
                        float f6 = fibVar3.q0;
                        if ((f4 < f5 * f6 || f4 > fibVar3.t0 * f6) && System.currentTimeMillis() - tw8Var.N > 500) {
                            tw8Var.N = System.currentTimeMillis();
                            yff yffVar4 = tw8Var.y;
                            S3 = (long) (tw8Var.d.s0 * r4.q0);
                            yffVar4.p0(S3, false);
                            tw8Var.w(true);
                        }
                    }
                    tw8Var.J.setProgress(S3);
                    if (tw8Var.y.c0()) {
                        nm.r(sw8Var3);
                        nm.i3(sw8Var3, (long) (1000.0f / nm.r));
                        break;
                    }
                }
                break;
            default:
                udf udfVar = tw8Var.n;
                if (udfVar != null) {
                    mk4 mk4Var = udfVar.b;
                    if (mk4Var != null) {
                        mk4Var.postRunnable(new kk4(mk4Var, b2));
                    }
                    udfVar.a = null;
                    tw8Var.removeView(tw8Var.n);
                    tw8Var.n = null;
                    break;
                }
                break;
        }
    }
}
