// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp6 b;

    public /* synthetic */ gp6(xp6 xp6Var, byte b) {
        this.a = b;
        this.b = xp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        xp6 xp6Var = this.b;
        switch (b) {
            case 0:
                xp6Var.C0();
                break;
            case 1:
                uv5 uv5Var = xp6Var.J;
                if (uv5Var != null) {
                    xp6Var.I.h(uv5Var);
                    xp6Var.J = null;
                    break;
                }
                break;
            case 2:
                xp6Var.F0();
                break;
            case 3:
                xp6Var.getLocationController().o(0, xp6Var.p0, true);
                xp6Var.y = false;
                break;
            case 4:
                mc5 mc5Var = xp6Var.I;
                if (mc5Var != null) {
                    mc5Var.n(an.M(70.0f), 0, an.M(70.0f), xp6Var.w0());
                }
                if (!xp6Var.R.getRadiusSet()) {
                    double d = xp6Var.P;
                    ti4 ti4Var = xp6Var.O;
                    if (d > 0.0d) {
                        ti4Var.B(d);
                    } else if (ti4Var != null) {
                        ti4Var.z();
                        xp6Var.O = null;
                    }
                }
                xp6Var.R = null;
                break;
            case 5:
                xp6Var.L0();
                break;
            case 6:
                xp6Var.L0();
                break;
            default:
                an.h3(new gp6(xp6Var, b2));
                break;
        }
    }
}
