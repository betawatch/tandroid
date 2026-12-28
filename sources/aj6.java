// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;

    public /* synthetic */ aj6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.C0();
                break;
            case 1:
                fq5 fq5Var = qj6Var.J;
                if (fq5Var != null) {
                    qj6Var.I.h(fq5Var);
                    qj6Var.J = null;
                    break;
                }
                break;
            case 2:
                qj6Var.F0();
                break;
            case 3:
                qj6Var.getLocationController().o(0, qj6Var.p0, true);
                qj6Var.y = false;
                break;
            case 4:
                j85 j85Var = qj6Var.I;
                if (j85Var != null) {
                    j85Var.n(nm.M(70.0f), 0, nm.M(70.0f), qj6Var.w0());
                }
                if (!qj6Var.R.getRadiusSet()) {
                    double d = qj6Var.P;
                    dy3 dy3Var = qj6Var.O;
                    if (d > 0.0d) {
                        dy3Var.I(d);
                    } else if (dy3Var != null) {
                        dy3Var.B();
                        qj6Var.O = null;
                    }
                }
                qj6Var.R = null;
                break;
            case 5:
                qj6Var.L0();
                break;
            case 6:
                qj6Var.L0();
                break;
            default:
                nm.h3(new aj6(qj6Var, b2));
                break;
        }
    }
}
