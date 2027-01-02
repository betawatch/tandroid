// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro8 b;

    public /* synthetic */ qo8(ro8 ro8Var, byte b) {
        this.a = b;
        this.b = ro8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ro8 ro8Var = this.b;
        switch (b) {
            case 0:
                ro8Var.r();
                break;
            case 1:
                ro8Var.m(0L);
                break;
            case 2:
                qo8 qo8Var = ro8Var.O;
                aof aofVar = ro8Var.e;
                if (aofVar != null && ro8Var.J != null) {
                    long S = aofVar.S();
                    if (ro8Var.getDuration() > 1) {
                        float duration = S / ro8Var.getDuration();
                        if (!ro8Var.J.s1) {
                            s5b s5bVar = ro8Var.d;
                            if ((duration < s5bVar.Z || duration > s5bVar.a0) && System.currentTimeMillis() - ro8Var.N > 500) {
                                ro8Var.N = System.currentTimeMillis();
                                aof aofVar2 = ro8Var.e;
                                S = (long) (ro8Var.d.Z * ro8Var.getDuration());
                                aofVar2.p0(S, false);
                                ro8Var.w(true);
                                ro8Var.y(true);
                                ro8Var.J.setProgress(ro8Var.e.S());
                            }
                        }
                        ro8Var.w(S < ro8Var.M);
                        ro8Var.y(S < ro8Var.M);
                        ro8Var.J.setProgress(ro8Var.e.S());
                    } else {
                        ro8Var.J.setProgress(ro8Var.e.S());
                    }
                    if (ro8Var.e.c0()) {
                        pm.r(qo8Var);
                        pm.i3(qo8Var, (long) (1000.0f / pm.r));
                    }
                    ro8Var.M = S;
                    break;
                }
                break;
            case 3:
                qo8 qo8Var2 = ro8Var.P;
                if (ro8Var.H != null && ro8Var.e == null && ro8Var.y == null && ro8Var.J != null && !ro8Var.i()) {
                    long S2 = ro8Var.H.S();
                    s5b s5bVar2 = ro8Var.d;
                    if (s5bVar2 != null) {
                        float f = S2;
                        float f2 = s5bVar2.E;
                        float f3 = s5bVar2.C;
                        if ((f < f2 * f3 || f > s5bVar2.F * f3) && System.currentTimeMillis() - ro8Var.N > 500) {
                            ro8Var.N = System.currentTimeMillis();
                            aof aofVar3 = ro8Var.H;
                            S2 = (long) (ro8Var.d.E * r3.C);
                            aofVar3.p0(S2, false);
                        }
                    }
                    ro8Var.J.setProgress(S2);
                    if (ro8Var.H.c0()) {
                        pm.r(qo8Var2);
                        pm.i3(qo8Var2, (long) (1000.0f / pm.r));
                        break;
                    }
                }
                break;
            case 4:
                qo8 qo8Var3 = ro8Var.Q;
                if (ro8Var.y != null && ro8Var.e == null && !ro8Var.i() && ro8Var.J != null) {
                    long S3 = ro8Var.y.S();
                    s5b s5bVar3 = ro8Var.d;
                    if (s5bVar3 != null) {
                        float f4 = S3;
                        float f5 = s5bVar3.s0;
                        float f6 = s5bVar3.q0;
                        if ((f4 < f5 * f6 || f4 > s5bVar3.t0 * f6) && System.currentTimeMillis() - ro8Var.N > 500) {
                            ro8Var.N = System.currentTimeMillis();
                            aof aofVar4 = ro8Var.y;
                            S3 = (long) (ro8Var.d.s0 * r4.q0);
                            aofVar4.p0(S3, false);
                            ro8Var.w(true);
                        }
                    }
                    ro8Var.J.setProgress(S3);
                    if (ro8Var.y.c0()) {
                        pm.r(qo8Var3);
                        pm.i3(qo8Var3, (long) (1000.0f / pm.r));
                        break;
                    }
                }
                break;
            default:
                xlf xlfVar = ro8Var.n;
                if (xlfVar != null) {
                    jg4 jg4Var = xlfVar.b;
                    if (jg4Var != null) {
                        jg4Var.postRunnable(new hg4(jg4Var, b2));
                    }
                    xlfVar.a = null;
                    ro8Var.removeView(ro8Var.n);
                    ro8Var.n = null;
                    break;
                }
                break;
        }
    }
}
