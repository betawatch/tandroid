// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq6 b;

    public /* synthetic */ kp6(bq6 bq6Var, byte b) {
        this.a = b;
        this.b = bq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        bq6 bq6Var = this.b;
        switch (b) {
            case 0:
                bq6Var.C0();
                break;
            case 1:
                zv5 zv5Var = bq6Var.J;
                if (zv5Var != null) {
                    bq6Var.I.h(zv5Var);
                    bq6Var.J = null;
                    break;
                }
                break;
            case 2:
                bq6Var.F0();
                break;
            case 3:
                bq6Var.getLocationController().o(0, bq6Var.p0, true);
                bq6Var.y = false;
                break;
            case 4:
                pc5 pc5Var = bq6Var.I;
                if (pc5Var != null) {
                    pc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), bq6Var.w0());
                }
                if (!bq6Var.R.getRadiusSet()) {
                    double d = bq6Var.P;
                    yi4 yi4Var = bq6Var.O;
                    if (d > 0.0d) {
                        yi4Var.C(d);
                    } else if (yi4Var != null) {
                        yi4Var.z();
                        bq6Var.O = null;
                    }
                }
                bq6Var.R = null;
                break;
            case 5:
                bq6Var.L0();
                break;
            case 6:
                bq6Var.L0();
                break;
            default:
                cn.g3(new kp6(bq6Var, b2));
                break;
        }
    }
}
