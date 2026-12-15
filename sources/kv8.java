// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv8 b;

    public /* synthetic */ kv8(mv8 mv8Var, byte b) {
        this.a = b;
        this.b = mv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        mv8 mv8Var = this.b;
        switch (b) {
            case 0:
                mv8Var.r();
                break;
            case 1:
                mv8Var.m(0L);
                break;
            case 2:
                kv8 kv8Var = mv8Var.L;
                xpc xpcVar = mv8Var.e;
                if (xpcVar != null && mv8Var.G != null) {
                    long S = xpcVar.S();
                    if (mv8Var.getDuration() > 1) {
                        float duration = S / mv8Var.getDuration();
                        if (!mv8Var.G.n1) {
                            iib iibVar = mv8Var.d;
                            if ((duration < iibVar.Z || duration > iibVar.a0) && System.currentTimeMillis() - mv8Var.K > 500) {
                                mv8Var.K = System.currentTimeMillis();
                                xpc xpcVar2 = mv8Var.e;
                                S = (long) (mv8Var.d.Z * mv8Var.getDuration());
                                xpcVar2.p0(S, false);
                                mv8Var.w(true);
                                mv8Var.y(true);
                                mv8Var.G.setProgress(mv8Var.e.S());
                            }
                        }
                        mv8Var.w(S < mv8Var.J);
                        mv8Var.y(S < mv8Var.J);
                        mv8Var.G.setProgress(mv8Var.e.S());
                    } else {
                        mv8Var.G.setProgress(mv8Var.e.S());
                    }
                    if (mv8Var.e.c0()) {
                        bm.r(kv8Var);
                        bm.g3(kv8Var, (long) (1000.0f / bm.r));
                    }
                    mv8Var.J = S;
                    break;
                }
                break;
            case 3:
                kv8 kv8Var2 = mv8Var.M;
                if (mv8Var.E != null && mv8Var.e == null && mv8Var.y == null && mv8Var.G != null && !mv8Var.i()) {
                    long S2 = mv8Var.E.S();
                    iib iibVar2 = mv8Var.d;
                    if (iibVar2 != null) {
                        float f = S2;
                        float f2 = iibVar2.E;
                        float f3 = iibVar2.C;
                        if ((f < f2 * f3 || f > iibVar2.F * f3) && System.currentTimeMillis() - mv8Var.K > 500) {
                            mv8Var.K = System.currentTimeMillis();
                            xpc xpcVar3 = mv8Var.E;
                            S2 = (long) (mv8Var.d.E * r3.C);
                            xpcVar3.p0(S2, false);
                        }
                    }
                    mv8Var.G.setProgress(S2);
                    if (mv8Var.E.c0()) {
                        bm.r(kv8Var2);
                        bm.g3(kv8Var2, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            case 4:
                kv8 kv8Var3 = mv8Var.N;
                if (mv8Var.y != null && mv8Var.e == null && !mv8Var.i() && mv8Var.G != null) {
                    long S3 = mv8Var.y.S();
                    iib iibVar3 = mv8Var.d;
                    if (iibVar3 != null) {
                        float f4 = S3;
                        float f5 = iibVar3.s0;
                        float f6 = iibVar3.q0;
                        if ((f4 < f5 * f6 || f4 > iibVar3.t0 * f6) && System.currentTimeMillis() - mv8Var.K > 500) {
                            mv8Var.K = System.currentTimeMillis();
                            xpc xpcVar4 = mv8Var.y;
                            S3 = (long) (mv8Var.d.s0 * r4.q0);
                            xpcVar4.p0(S3, false);
                            mv8Var.w(true);
                        }
                    }
                    mv8Var.G.setProgress(S3);
                    if (mv8Var.y.c0()) {
                        bm.r(kv8Var3);
                        bm.g3(kv8Var3, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            default:
                xoc xocVar = mv8Var.n;
                if (xocVar != null) {
                    sj4 sj4Var = xocVar.b;
                    if (sj4Var != null) {
                        sj4Var.postRunnable(new qj4(sj4Var, b2));
                    }
                    xocVar.a = null;
                    mv8Var.removeView(mv8Var.n);
                    mv8Var.n = null;
                    break;
                }
                break;
        }
    }
}
