// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp6 b;

    public /* synthetic */ ep6(vp6 vp6Var, byte b) {
        this.a = b;
        this.b = vp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        vp6 vp6Var = this.b;
        switch (b) {
            case 0:
                vp6Var.C0();
                break;
            case 1:
                sv5 sv5Var = vp6Var.J;
                if (sv5Var != null) {
                    vp6Var.I.h(sv5Var);
                    vp6Var.J = null;
                    break;
                }
                break;
            case 2:
                vp6Var.F0();
                break;
            case 3:
                vp6Var.getLocationController().o(0, vp6Var.p0, true);
                vp6Var.y = false;
                break;
            case 4:
                lc5 lc5Var = vp6Var.I;
                if (lc5Var != null) {
                    lc5Var.n(an.M(70.0f), 0, an.M(70.0f), vp6Var.w0());
                }
                if (!vp6Var.R.getRadiusSet()) {
                    double d = vp6Var.P;
                    si4 si4Var = vp6Var.O;
                    if (d > 0.0d) {
                        si4Var.B(d);
                    } else if (si4Var != null) {
                        si4Var.z();
                        vp6Var.O = null;
                    }
                }
                vp6Var.R = null;
                break;
            case 5:
                vp6Var.L0();
                break;
            case 6:
                vp6Var.L0();
                break;
            default:
                an.h3(new ep6(vp6Var, b2));
                break;
        }
    }
}
