// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n39 b;

    public /* synthetic */ m39(n39 n39Var, byte b) {
        this.a = b;
        this.b = n39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        n39 n39Var = this.b;
        switch (b) {
            case 0:
            case 5:
                n39Var.r();
                break;
            case 1:
                n39Var.m(0L);
                break;
            case 2:
                m39 m39Var = n39Var.O;
                rle rleVar = n39Var.e;
                if (rleVar != null && n39Var.J != null) {
                    long S = rleVar.S();
                    if (n39Var.getDuration() > 1) {
                        float duration = S / n39Var.getDuration();
                        if (!n39Var.J.s1) {
                            urb urbVar = n39Var.d;
                            if ((duration < urbVar.Z || duration > urbVar.a0) && System.currentTimeMillis() - n39Var.N > 500) {
                                n39Var.N = System.currentTimeMillis();
                                rle rleVar2 = n39Var.e;
                                S = (long) (n39Var.d.Z * n39Var.getDuration());
                                rleVar2.p0(S, false);
                                n39Var.w(true);
                                n39Var.y(true);
                                n39Var.J.setProgress(n39Var.e.S());
                            }
                        }
                        n39Var.w(S < n39Var.M);
                        n39Var.y(S < n39Var.M);
                        n39Var.J.setProgress(n39Var.e.S());
                    } else {
                        n39Var.J.setProgress(n39Var.e.S());
                    }
                    if (n39Var.e.c0()) {
                        an.r(m39Var);
                        an.i3(m39Var, (long) (1000.0f / an.r));
                    }
                    n39Var.M = S;
                    break;
                }
                break;
            case 3:
                m39 m39Var2 = n39Var.P;
                if (n39Var.H != null && n39Var.e == null && n39Var.y == null && n39Var.J != null && !n39Var.i()) {
                    long S2 = n39Var.H.S();
                    urb urbVar2 = n39Var.d;
                    if (urbVar2 != null) {
                        float f = S2;
                        float f2 = urbVar2.E;
                        float f3 = urbVar2.C;
                        if ((f < f2 * f3 || f > urbVar2.F * f3) && System.currentTimeMillis() - n39Var.N > 500) {
                            n39Var.N = System.currentTimeMillis();
                            rle rleVar3 = n39Var.H;
                            S2 = (long) (n39Var.d.E * r3.C);
                            rleVar3.p0(S2, false);
                        }
                    }
                    n39Var.J.setProgress(S2);
                    if (n39Var.H.c0()) {
                        an.r(m39Var2);
                        an.i3(m39Var2, (long) (1000.0f / an.r));
                        break;
                    }
                }
                break;
            case 4:
                m39 m39Var3 = n39Var.Q;
                if (n39Var.y != null && n39Var.e == null && !n39Var.i() && n39Var.J != null) {
                    long S3 = n39Var.y.S();
                    urb urbVar3 = n39Var.d;
                    if (urbVar3 != null) {
                        float f4 = S3;
                        float f5 = urbVar3.s0;
                        float f6 = urbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > urbVar3.t0 * f6) && System.currentTimeMillis() - n39Var.N > 500) {
                            n39Var.N = System.currentTimeMillis();
                            rle rleVar4 = n39Var.y;
                            S3 = (long) (n39Var.d.s0 * r4.q0);
                            rleVar4.p0(S3, false);
                            n39Var.w(true);
                        }
                    }
                    n39Var.J.setProgress(S3);
                    if (n39Var.y.c0()) {
                        an.r(m39Var3);
                        an.i3(m39Var3, (long) (1000.0f / an.r));
                        break;
                    }
                }
                break;
            default:
                oje ojeVar = n39Var.n;
                if (ojeVar != null) {
                    do4 do4Var = ojeVar.b;
                    if (do4Var != null) {
                        do4Var.postRunnable(new bo4(do4Var, b2));
                    }
                    ojeVar.a = null;
                    n39Var.removeView(n39Var.n);
                    n39Var.n = null;
                    break;
                }
                break;
        }
    }
}
