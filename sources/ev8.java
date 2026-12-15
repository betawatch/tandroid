// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ev8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv8 b;

    public /* synthetic */ ev8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                gv8Var.r();
                break;
            case 1:
                gv8Var.m(0L);
                break;
            case 2:
                ev8 ev8Var = gv8Var.L;
                mpc mpcVar = gv8Var.e;
                if (mpcVar != null && gv8Var.G != null) {
                    long S = mpcVar.S();
                    if (gv8Var.getDuration() > 1) {
                        float duration = S / gv8Var.getDuration();
                        if (!gv8Var.G.n1) {
                            whb whbVar = gv8Var.d;
                            if ((duration < whbVar.Z || duration > whbVar.a0) && System.currentTimeMillis() - gv8Var.K > 500) {
                                gv8Var.K = System.currentTimeMillis();
                                mpc mpcVar2 = gv8Var.e;
                                S = (long) (gv8Var.d.Z * gv8Var.getDuration());
                                mpcVar2.p0(S, false);
                                gv8Var.w(true);
                                gv8Var.y(true);
                                gv8Var.G.setProgress(gv8Var.e.S());
                            }
                        }
                        gv8Var.w(S < gv8Var.J);
                        gv8Var.y(S < gv8Var.J);
                        gv8Var.G.setProgress(gv8Var.e.S());
                    } else {
                        gv8Var.G.setProgress(gv8Var.e.S());
                    }
                    if (gv8Var.e.c0()) {
                        bm.r(ev8Var);
                        bm.g3(ev8Var, (long) (1000.0f / bm.r));
                    }
                    gv8Var.J = S;
                    break;
                }
                break;
            case 3:
                ev8 ev8Var2 = gv8Var.M;
                if (gv8Var.E != null && gv8Var.e == null && gv8Var.y == null && gv8Var.G != null && !gv8Var.i()) {
                    long S2 = gv8Var.E.S();
                    whb whbVar2 = gv8Var.d;
                    if (whbVar2 != null) {
                        float f = S2;
                        float f2 = whbVar2.E;
                        float f3 = whbVar2.C;
                        if ((f < f2 * f3 || f > whbVar2.F * f3) && System.currentTimeMillis() - gv8Var.K > 500) {
                            gv8Var.K = System.currentTimeMillis();
                            mpc mpcVar3 = gv8Var.E;
                            S2 = (long) (gv8Var.d.E * r3.C);
                            mpcVar3.p0(S2, false);
                        }
                    }
                    gv8Var.G.setProgress(S2);
                    if (gv8Var.E.c0()) {
                        bm.r(ev8Var2);
                        bm.g3(ev8Var2, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            case 4:
                ev8 ev8Var3 = gv8Var.N;
                if (gv8Var.y != null && gv8Var.e == null && !gv8Var.i() && gv8Var.G != null) {
                    long S3 = gv8Var.y.S();
                    whb whbVar3 = gv8Var.d;
                    if (whbVar3 != null) {
                        float f4 = S3;
                        float f5 = whbVar3.s0;
                        float f6 = whbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > whbVar3.t0 * f6) && System.currentTimeMillis() - gv8Var.K > 500) {
                            gv8Var.K = System.currentTimeMillis();
                            mpc mpcVar4 = gv8Var.y;
                            S3 = (long) (gv8Var.d.s0 * r4.q0);
                            mpcVar4.p0(S3, false);
                            gv8Var.w(true);
                        }
                    }
                    gv8Var.G.setProgress(S3);
                    if (gv8Var.y.c0()) {
                        bm.r(ev8Var3);
                        bm.g3(ev8Var3, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            default:
                moc mocVar = gv8Var.n;
                if (mocVar != null) {
                    pj4 pj4Var = mocVar.b;
                    if (pj4Var != null) {
                        pj4Var.postRunnable(new nj4(pj4Var, b2));
                    }
                    mocVar.a = null;
                    gv8Var.removeView(gv8Var.n);
                    gv8Var.n = null;
                    break;
                }
                break;
        }
    }
}
