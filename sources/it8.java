// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class it8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt8 b;

    public /* synthetic */ it8(jt8 jt8Var, byte b) {
        this.a = b;
        this.b = jt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jt8 jt8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                jt8Var.r();
                break;
            case 1:
                jt8Var.m(0L);
                break;
            case 2:
                it8 it8Var = jt8Var.L;
                inc incVar = jt8Var.e;
                if (incVar != null && jt8Var.G != null) {
                    long S = incVar.S();
                    if (jt8Var.getDuration() > 1) {
                        float duration = S / jt8Var.getDuration();
                        if (!jt8Var.G.n1) {
                            ufb ufbVar = jt8Var.d;
                            if ((duration < ufbVar.Z || duration > ufbVar.a0) && System.currentTimeMillis() - jt8Var.K > 500) {
                                jt8Var.K = System.currentTimeMillis();
                                inc incVar2 = jt8Var.e;
                                S = (long) (jt8Var.d.Z * jt8Var.getDuration());
                                incVar2.p0(S, false);
                                jt8Var.w(true);
                                jt8Var.y(true);
                                jt8Var.G.setProgress(jt8Var.e.S());
                            }
                        }
                        jt8Var.w(S < jt8Var.J);
                        jt8Var.y(S < jt8Var.J);
                        jt8Var.G.setProgress(jt8Var.e.S());
                    } else {
                        jt8Var.G.setProgress(jt8Var.e.S());
                    }
                    if (jt8Var.e.c0()) {
                        ul.r(it8Var);
                        ul.f3(it8Var, (long) (1000.0f / ul.r));
                    }
                    jt8Var.J = S;
                    break;
                }
                break;
            case 3:
                it8 it8Var2 = jt8Var.M;
                if (jt8Var.E != null && jt8Var.e == null && jt8Var.y == null && jt8Var.G != null && !jt8Var.i()) {
                    long S2 = jt8Var.E.S();
                    ufb ufbVar2 = jt8Var.d;
                    if (ufbVar2 != null) {
                        float f = S2;
                        float f2 = ufbVar2.E;
                        float f3 = ufbVar2.C;
                        if ((f < f2 * f3 || f > ufbVar2.F * f3) && System.currentTimeMillis() - jt8Var.K > 500) {
                            jt8Var.K = System.currentTimeMillis();
                            inc incVar3 = jt8Var.E;
                            S2 = (long) (jt8Var.d.E * r3.C);
                            incVar3.p0(S2, false);
                        }
                    }
                    jt8Var.G.setProgress(S2);
                    if (jt8Var.E.c0()) {
                        ul.r(it8Var2);
                        ul.f3(it8Var2, (long) (1000.0f / ul.r));
                        break;
                    }
                }
                break;
            case 4:
                it8 it8Var3 = jt8Var.N;
                if (jt8Var.y != null && jt8Var.e == null && !jt8Var.i() && jt8Var.G != null) {
                    long S3 = jt8Var.y.S();
                    ufb ufbVar3 = jt8Var.d;
                    if (ufbVar3 != null) {
                        float f4 = S3;
                        float f5 = ufbVar3.s0;
                        float f6 = ufbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > ufbVar3.t0 * f6) && System.currentTimeMillis() - jt8Var.K > 500) {
                            jt8Var.K = System.currentTimeMillis();
                            inc incVar4 = jt8Var.y;
                            S3 = (long) (jt8Var.d.s0 * r4.q0);
                            incVar4.p0(S3, false);
                            jt8Var.w(true);
                        }
                    }
                    jt8Var.G.setProgress(S3);
                    if (jt8Var.y.c0()) {
                        ul.r(it8Var3);
                        ul.f3(it8Var3, (long) (1000.0f / ul.r));
                        break;
                    }
                }
                break;
            default:
                hmc hmcVar = jt8Var.n;
                if (hmcVar != null) {
                    zi4 zi4Var = hmcVar.b;
                    if (zi4Var != null) {
                        zi4Var.postRunnable(new xi4(zi4Var, b2));
                    }
                    hmcVar.a = null;
                    jt8Var.removeView(jt8Var.n);
                    jt8Var.n = null;
                    break;
                }
                break;
        }
    }
}
