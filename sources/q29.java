// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class q29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s29 b;

    public /* synthetic */ q29(s29 s29Var, byte b) {
        this.a = b;
        this.b = s29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        s29 s29Var = this.b;
        switch (b) {
            case 0:
            case 5:
                s29Var.r();
                break;
            case 1:
                s29Var.m(0L);
                break;
            case 2:
                q29 q29Var = s29Var.O;
                a1d a1dVar = s29Var.e;
                if (a1dVar != null && s29Var.J != null) {
                    long S = a1dVar.S();
                    if (s29Var.getDuration() > 1) {
                        float duration = S / s29Var.getDuration();
                        if (!s29Var.J.s1) {
                            crb crbVar = s29Var.d;
                            if ((duration < crbVar.Z || duration > crbVar.a0) && System.currentTimeMillis() - s29Var.N > 500) {
                                s29Var.N = System.currentTimeMillis();
                                a1d a1dVar2 = s29Var.e;
                                S = (long) (s29Var.d.Z * s29Var.getDuration());
                                a1dVar2.p0(S, false);
                                s29Var.w(true);
                                s29Var.y(true);
                                s29Var.J.setProgress(s29Var.e.S());
                            }
                        }
                        s29Var.w(S < s29Var.M);
                        s29Var.y(S < s29Var.M);
                        s29Var.J.setProgress(s29Var.e.S());
                    } else {
                        s29Var.J.setProgress(s29Var.e.S());
                    }
                    if (s29Var.e.c0()) {
                        cn.r(q29Var);
                        cn.h3(q29Var, (long) (1000.0f / cn.r));
                    }
                    s29Var.M = S;
                    break;
                }
                break;
            case 3:
                q29 q29Var2 = s29Var.P;
                if (s29Var.H != null && s29Var.e == null && s29Var.y == null && s29Var.J != null && !s29Var.i()) {
                    long S2 = s29Var.H.S();
                    crb crbVar2 = s29Var.d;
                    if (crbVar2 != null) {
                        float f = S2;
                        float f2 = crbVar2.E;
                        float f3 = crbVar2.C;
                        if ((f < f2 * f3 || f > crbVar2.F * f3) && System.currentTimeMillis() - s29Var.N > 500) {
                            s29Var.N = System.currentTimeMillis();
                            a1d a1dVar3 = s29Var.H;
                            S2 = (long) (s29Var.d.E * r3.C);
                            a1dVar3.p0(S2, false);
                        }
                    }
                    s29Var.J.setProgress(S2);
                    if (s29Var.H.c0()) {
                        cn.r(q29Var2);
                        cn.h3(q29Var2, (long) (1000.0f / cn.r));
                        break;
                    }
                }
                break;
            case 4:
                q29 q29Var3 = s29Var.Q;
                if (s29Var.y != null && s29Var.e == null && !s29Var.i() && s29Var.J != null) {
                    long S3 = s29Var.y.S();
                    crb crbVar3 = s29Var.d;
                    if (crbVar3 != null) {
                        float f4 = S3;
                        float f5 = crbVar3.s0;
                        float f6 = crbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > crbVar3.t0 * f6) && System.currentTimeMillis() - s29Var.N > 500) {
                            s29Var.N = System.currentTimeMillis();
                            a1d a1dVar4 = s29Var.y;
                            S3 = (long) (s29Var.d.s0 * r4.q0);
                            a1dVar4.p0(S3, false);
                            s29Var.w(true);
                        }
                    }
                    s29Var.J.setProgress(S3);
                    if (s29Var.y.c0()) {
                        cn.r(q29Var3);
                        cn.h3(q29Var3, (long) (1000.0f / cn.r));
                        break;
                    }
                }
                break;
            default:
                xyc xycVar = s29Var.n;
                if (xycVar != null) {
                    io4 io4Var = xycVar.b;
                    if (io4Var != null) {
                        io4Var.postRunnable(new go4(io4Var, b2));
                    }
                    xycVar.a = null;
                    s29Var.removeView(s29Var.n);
                    s29Var.n = null;
                    break;
                }
                break;
        }
    }
}
