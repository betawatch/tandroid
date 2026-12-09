// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ou8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu8 b;

    public /* synthetic */ ou8(pu8 pu8Var, byte b) {
        this.a = b;
        this.b = pu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        pu8 pu8Var = this.b;
        switch (b) {
            case 0:
                pu8Var.r();
                break;
            case 1:
                pu8Var.m(0L);
                break;
            case 2:
                ou8 ou8Var = pu8Var.L;
                doc docVar = pu8Var.e;
                if (docVar != null && pu8Var.G != null) {
                    long S = docVar.S();
                    if (pu8Var.getDuration() > 1) {
                        float duration = S / pu8Var.getDuration();
                        if (!pu8Var.G.n1) {
                            pgb pgbVar = pu8Var.d;
                            if ((duration < pgbVar.Z || duration > pgbVar.a0) && System.currentTimeMillis() - pu8Var.K > 500) {
                                pu8Var.K = System.currentTimeMillis();
                                doc docVar2 = pu8Var.e;
                                S = (long) (pu8Var.d.Z * pu8Var.getDuration());
                                docVar2.p0(S, false);
                                pu8Var.w(true);
                                pu8Var.y(true);
                                pu8Var.G.setProgress(pu8Var.e.S());
                            }
                        }
                        pu8Var.w(S < pu8Var.J);
                        pu8Var.y(S < pu8Var.J);
                        pu8Var.G.setProgress(pu8Var.e.S());
                    } else {
                        pu8Var.G.setProgress(pu8Var.e.S());
                    }
                    if (pu8Var.e.c0()) {
                        bm.r(ou8Var);
                        bm.g3(ou8Var, (long) (1000.0f / bm.r));
                    }
                    pu8Var.J = S;
                    break;
                }
                break;
            case 3:
                ou8 ou8Var2 = pu8Var.M;
                if (pu8Var.E != null && pu8Var.e == null && pu8Var.y == null && pu8Var.G != null && !pu8Var.i()) {
                    long S2 = pu8Var.E.S();
                    pgb pgbVar2 = pu8Var.d;
                    if (pgbVar2 != null) {
                        float f = S2;
                        float f2 = pgbVar2.E;
                        float f3 = pgbVar2.C;
                        if ((f < f2 * f3 || f > pgbVar2.F * f3) && System.currentTimeMillis() - pu8Var.K > 500) {
                            pu8Var.K = System.currentTimeMillis();
                            doc docVar3 = pu8Var.E;
                            S2 = (long) (pu8Var.d.E * r3.C);
                            docVar3.p0(S2, false);
                        }
                    }
                    pu8Var.G.setProgress(S2);
                    if (pu8Var.E.c0()) {
                        bm.r(ou8Var2);
                        bm.g3(ou8Var2, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            case 4:
                ou8 ou8Var3 = pu8Var.N;
                if (pu8Var.y != null && pu8Var.e == null && !pu8Var.i() && pu8Var.G != null) {
                    long S3 = pu8Var.y.S();
                    pgb pgbVar3 = pu8Var.d;
                    if (pgbVar3 != null) {
                        float f4 = S3;
                        float f5 = pgbVar3.s0;
                        float f6 = pgbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > pgbVar3.t0 * f6) && System.currentTimeMillis() - pu8Var.K > 500) {
                            pu8Var.K = System.currentTimeMillis();
                            doc docVar4 = pu8Var.y;
                            S3 = (long) (pu8Var.d.s0 * r4.q0);
                            docVar4.p0(S3, false);
                            pu8Var.w(true);
                        }
                    }
                    pu8Var.G.setProgress(S3);
                    if (pu8Var.y.c0()) {
                        bm.r(ou8Var3);
                        bm.g3(ou8Var3, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            default:
                cnc cncVar = pu8Var.n;
                if (cncVar != null) {
                    dj4 dj4Var = cncVar.b;
                    if (dj4Var != null) {
                        dj4Var.postRunnable(new bj4(dj4Var, b2));
                    }
                    cncVar.a = null;
                    pu8Var.removeView(pu8Var.n);
                    pu8Var.n = null;
                    break;
                }
                break;
        }
    }
}
