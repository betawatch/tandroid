// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe6 b;

    public /* synthetic */ ce6(qe6 qe6Var, byte b) {
        this.a = b;
        this.b = qe6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        qe6 qe6Var = this.b;
        switch (b) {
            case 0:
                qe6Var.C0();
                break;
            case 1:
                dl5 dl5Var = qe6Var.J;
                if (dl5Var != null) {
                    qe6Var.I.h(dl5Var);
                    qe6Var.J = null;
                    break;
                }
                break;
            case 2:
                qe6Var.F0();
                break;
            case 3:
                qe6Var.getLocationController().o(0, qe6Var.p0, true);
                qe6Var.y = false;
                break;
            case 4:
                t35 t35Var = qe6Var.I;
                if (t35Var != null) {
                    t35Var.n(pm.M(70.0f), 0, pm.M(70.0f), qe6Var.w0());
                }
                if (!qe6Var.R.getRadiusSet()) {
                    double d = qe6Var.P;
                    cu3 cu3Var = qe6Var.O;
                    if (d > 0.0d) {
                        cu3Var.O(d);
                    } else if (cu3Var != null) {
                        cu3Var.K();
                        qe6Var.O = null;
                    }
                }
                qe6Var.R = null;
                break;
            case 5:
                qe6Var.L0();
                break;
            case 6:
                qe6Var.L0();
                break;
            default:
                pm.h3(new ce6(qe6Var, b2));
                break;
        }
    }
}
