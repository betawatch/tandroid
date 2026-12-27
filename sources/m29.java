// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n29 b;

    public /* synthetic */ m29(n29 n29Var, byte b) {
        this.a = b;
        this.b = n29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        n29 n29Var = this.b;
        switch (b) {
            case 0:
            case 5:
                n29Var.r();
                break;
            case 1:
                n29Var.m(0L);
                break;
            case 2:
                m29 m29Var = n29Var.O;
                cke ckeVar = n29Var.e;
                if (ckeVar != null && n29Var.J != null) {
                    long S = ckeVar.S();
                    if (n29Var.getDuration() > 1) {
                        float duration = S / n29Var.getDuration();
                        if (!n29Var.J.s1) {
                            vqb vqbVar = n29Var.d;
                            if ((duration < vqbVar.Z || duration > vqbVar.a0) && System.currentTimeMillis() - n29Var.N > 500) {
                                n29Var.N = System.currentTimeMillis();
                                cke ckeVar2 = n29Var.e;
                                S = (long) (n29Var.d.Z * n29Var.getDuration());
                                ckeVar2.p0(S, false);
                                n29Var.w(true);
                                n29Var.y(true);
                                n29Var.J.setProgress(n29Var.e.S());
                            }
                        }
                        n29Var.w(S < n29Var.M);
                        n29Var.y(S < n29Var.M);
                        n29Var.J.setProgress(n29Var.e.S());
                    } else {
                        n29Var.J.setProgress(n29Var.e.S());
                    }
                    if (n29Var.e.c0()) {
                        an.r(m29Var);
                        an.i3(m29Var, (long) (1000.0f / an.r));
                    }
                    n29Var.M = S;
                    break;
                }
                break;
            case 3:
                m29 m29Var2 = n29Var.P;
                if (n29Var.H != null && n29Var.e == null && n29Var.y == null && n29Var.J != null && !n29Var.i()) {
                    long S2 = n29Var.H.S();
                    vqb vqbVar2 = n29Var.d;
                    if (vqbVar2 != null) {
                        float f = S2;
                        float f2 = vqbVar2.E;
                        float f3 = vqbVar2.C;
                        if ((f < f2 * f3 || f > vqbVar2.F * f3) && System.currentTimeMillis() - n29Var.N > 500) {
                            n29Var.N = System.currentTimeMillis();
                            cke ckeVar3 = n29Var.H;
                            S2 = (long) (n29Var.d.E * r3.C);
                            ckeVar3.p0(S2, false);
                        }
                    }
                    n29Var.J.setProgress(S2);
                    if (n29Var.H.c0()) {
                        an.r(m29Var2);
                        an.i3(m29Var2, (long) (1000.0f / an.r));
                        break;
                    }
                }
                break;
            case 4:
                m29 m29Var3 = n29Var.Q;
                if (n29Var.y != null && n29Var.e == null && !n29Var.i() && n29Var.J != null) {
                    long S3 = n29Var.y.S();
                    vqb vqbVar3 = n29Var.d;
                    if (vqbVar3 != null) {
                        float f4 = S3;
                        float f5 = vqbVar3.s0;
                        float f6 = vqbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > vqbVar3.t0 * f6) && System.currentTimeMillis() - n29Var.N > 500) {
                            n29Var.N = System.currentTimeMillis();
                            cke ckeVar4 = n29Var.y;
                            S3 = (long) (n29Var.d.s0 * r4.q0);
                            ckeVar4.p0(S3, false);
                            n29Var.w(true);
                        }
                    }
                    n29Var.J.setProgress(S3);
                    if (n29Var.y.c0()) {
                        an.r(m29Var3);
                        an.i3(m29Var3, (long) (1000.0f / an.r));
                        break;
                    }
                }
                break;
            default:
                zhe zheVar = n29Var.n;
                if (zheVar != null) {
                    co4 co4Var = zheVar.b;
                    if (co4Var != null) {
                        co4Var.postRunnable(new ao4(co4Var, b2));
                    }
                    zheVar.a = null;
                    n29Var.removeView(n29Var.n);
                    n29Var.n = null;
                    break;
                }
                break;
        }
    }
}
