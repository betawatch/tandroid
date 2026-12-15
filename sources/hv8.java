// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv8 b;

    public /* synthetic */ hv8(jv8 jv8Var, byte b) {
        this.a = b;
        this.b = jv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jv8 jv8Var = this.b;
        switch (b) {
            case 0:
                jv8Var.r();
                break;
            case 1:
                jv8Var.m(0L);
                break;
            case 2:
                hv8 hv8Var = jv8Var.L;
                tpc tpcVar = jv8Var.e;
                if (tpcVar != null && jv8Var.G != null) {
                    long S = tpcVar.S();
                    if (jv8Var.getDuration() > 1) {
                        float duration = S / jv8Var.getDuration();
                        if (!jv8Var.G.n1) {
                            dib dibVar = jv8Var.d;
                            if ((duration < dibVar.Z || duration > dibVar.a0) && System.currentTimeMillis() - jv8Var.K > 500) {
                                jv8Var.K = System.currentTimeMillis();
                                tpc tpcVar2 = jv8Var.e;
                                S = (long) (jv8Var.d.Z * jv8Var.getDuration());
                                tpcVar2.p0(S, false);
                                jv8Var.w(true);
                                jv8Var.y(true);
                                jv8Var.G.setProgress(jv8Var.e.S());
                            }
                        }
                        jv8Var.w(S < jv8Var.J);
                        jv8Var.y(S < jv8Var.J);
                        jv8Var.G.setProgress(jv8Var.e.S());
                    } else {
                        jv8Var.G.setProgress(jv8Var.e.S());
                    }
                    if (jv8Var.e.c0()) {
                        bm.r(hv8Var);
                        bm.g3(hv8Var, (long) (1000.0f / bm.r));
                    }
                    jv8Var.J = S;
                    break;
                }
                break;
            case 3:
                hv8 hv8Var2 = jv8Var.M;
                if (jv8Var.E != null && jv8Var.e == null && jv8Var.y == null && jv8Var.G != null && !jv8Var.i()) {
                    long S2 = jv8Var.E.S();
                    dib dibVar2 = jv8Var.d;
                    if (dibVar2 != null) {
                        float f = S2;
                        float f2 = dibVar2.E;
                        float f3 = dibVar2.C;
                        if ((f < f2 * f3 || f > dibVar2.F * f3) && System.currentTimeMillis() - jv8Var.K > 500) {
                            jv8Var.K = System.currentTimeMillis();
                            tpc tpcVar3 = jv8Var.E;
                            S2 = (long) (jv8Var.d.E * r3.C);
                            tpcVar3.p0(S2, false);
                        }
                    }
                    jv8Var.G.setProgress(S2);
                    if (jv8Var.E.c0()) {
                        bm.r(hv8Var2);
                        bm.g3(hv8Var2, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            case 4:
                hv8 hv8Var3 = jv8Var.N;
                if (jv8Var.y != null && jv8Var.e == null && !jv8Var.i() && jv8Var.G != null) {
                    long S3 = jv8Var.y.S();
                    dib dibVar3 = jv8Var.d;
                    if (dibVar3 != null) {
                        float f4 = S3;
                        float f5 = dibVar3.s0;
                        float f6 = dibVar3.q0;
                        if ((f4 < f5 * f6 || f4 > dibVar3.t0 * f6) && System.currentTimeMillis() - jv8Var.K > 500) {
                            jv8Var.K = System.currentTimeMillis();
                            tpc tpcVar4 = jv8Var.y;
                            S3 = (long) (jv8Var.d.s0 * r4.q0);
                            tpcVar4.p0(S3, false);
                            jv8Var.w(true);
                        }
                    }
                    jv8Var.G.setProgress(S3);
                    if (jv8Var.y.c0()) {
                        bm.r(hv8Var3);
                        bm.g3(hv8Var3, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            default:
                toc tocVar = jv8Var.n;
                if (tocVar != null) {
                    rj4 rj4Var = tocVar.b;
                    if (rj4Var != null) {
                        rj4Var.postRunnable(new pj4(rj4Var, b2));
                    }
                    tocVar.a = null;
                    jv8Var.removeView(jv8Var.n);
                    jv8Var.n = null;
                    break;
                }
                break;
        }
    }
}
