// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m22 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ m22(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // d6
    public final void b(int i) {
        p22 p22Var;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                p22 p22Var2 = b32Var.H1;
                if (i != -1) {
                    p22Var2.J(i);
                    break;
                } else if (!p22Var2.s()) {
                    b32Var.dismiss();
                    break;
                }
                break;
            default:
                qta qtaVar = b32Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (p22Var = b32Var.j4) != null) {
                                    p22Var.J(i);
                                    break;
                                } else {
                                    b32Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                qtaVar.T(b32Var.o2, b32Var.w2);
                                break;
                            }
                        } else {
                            t7 t7Var = b32Var.u2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        b32Var.s2.callOnClick();
                        break;
                    }
                } else {
                    qtaVar.T(b32Var.l2, b32Var.q2);
                    break;
                }
                break;
        }
    }
}
