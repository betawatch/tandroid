// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv8 b;

    public /* synthetic */ iv8(kv8 kv8Var, byte b) {
        this.a = b;
        this.b = kv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        kv8 kv8Var = this.b;
        switch (b) {
            case 0:
                kv8Var.r();
                break;
            case 1:
                kv8Var.m(0L);
                break;
            case 2:
                iv8 iv8Var = kv8Var.L;
                vpc vpcVar = kv8Var.e;
                if (vpcVar != null && kv8Var.G != null) {
                    long S = vpcVar.S();
                    if (kv8Var.getDuration() > 1) {
                        float duration = S / kv8Var.getDuration();
                        if (!kv8Var.G.n1) {
                            gib gibVar = kv8Var.d;
                            if ((duration < gibVar.Z || duration > gibVar.a0) && System.currentTimeMillis() - kv8Var.K > 500) {
                                kv8Var.K = System.currentTimeMillis();
                                vpc vpcVar2 = kv8Var.e;
                                S = (long) (kv8Var.d.Z * kv8Var.getDuration());
                                vpcVar2.p0(S, false);
                                kv8Var.w(true);
                                kv8Var.y(true);
                                kv8Var.G.setProgress(kv8Var.e.S());
                            }
                        }
                        kv8Var.w(S < kv8Var.J);
                        kv8Var.y(S < kv8Var.J);
                        kv8Var.G.setProgress(kv8Var.e.S());
                    } else {
                        kv8Var.G.setProgress(kv8Var.e.S());
                    }
                    if (kv8Var.e.c0()) {
                        bm.r(iv8Var);
                        bm.g3(iv8Var, (long) (1000.0f / bm.r));
                    }
                    kv8Var.J = S;
                    break;
                }
                break;
            case 3:
                iv8 iv8Var2 = kv8Var.M;
                if (kv8Var.E != null && kv8Var.e == null && kv8Var.y == null && kv8Var.G != null && !kv8Var.i()) {
                    long S2 = kv8Var.E.S();
                    gib gibVar2 = kv8Var.d;
                    if (gibVar2 != null) {
                        float f = S2;
                        float f2 = gibVar2.E;
                        float f3 = gibVar2.C;
                        if ((f < f2 * f3 || f > gibVar2.F * f3) && System.currentTimeMillis() - kv8Var.K > 500) {
                            kv8Var.K = System.currentTimeMillis();
                            vpc vpcVar3 = kv8Var.E;
                            S2 = (long) (kv8Var.d.E * r3.C);
                            vpcVar3.p0(S2, false);
                        }
                    }
                    kv8Var.G.setProgress(S2);
                    if (kv8Var.E.c0()) {
                        bm.r(iv8Var2);
                        bm.g3(iv8Var2, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            case 4:
                iv8 iv8Var3 = kv8Var.N;
                if (kv8Var.y != null && kv8Var.e == null && !kv8Var.i() && kv8Var.G != null) {
                    long S3 = kv8Var.y.S();
                    gib gibVar3 = kv8Var.d;
                    if (gibVar3 != null) {
                        float f4 = S3;
                        float f5 = gibVar3.s0;
                        float f6 = gibVar3.q0;
                        if ((f4 < f5 * f6 || f4 > gibVar3.t0 * f6) && System.currentTimeMillis() - kv8Var.K > 500) {
                            kv8Var.K = System.currentTimeMillis();
                            vpc vpcVar4 = kv8Var.y;
                            S3 = (long) (kv8Var.d.s0 * r4.q0);
                            vpcVar4.p0(S3, false);
                            kv8Var.w(true);
                        }
                    }
                    kv8Var.G.setProgress(S3);
                    if (kv8Var.y.c0()) {
                        bm.r(iv8Var3);
                        bm.g3(iv8Var3, (long) (1000.0f / bm.r));
                        break;
                    }
                }
                break;
            default:
                voc vocVar = kv8Var.n;
                if (vocVar != null) {
                    sj4 sj4Var = vocVar.b;
                    if (sj4Var != null) {
                        sj4Var.postRunnable(new qj4(sj4Var, b2));
                    }
                    vocVar.a = null;
                    kv8Var.removeView(kv8Var.n);
                    kv8Var.n = null;
                    break;
                }
                break;
        }
    }
}
