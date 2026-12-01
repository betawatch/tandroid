// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u12 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ u12(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override // d6
    public final void b(int i) {
        x12 x12Var;
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                x12 x12Var2 = j22Var.H1;
                if (i != -1) {
                    x12Var2.J(i);
                    break;
                } else if (!x12Var2.r()) {
                    j22Var.dismiss();
                    break;
                }
                break;
            default:
                kqa kqaVar = j22Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (x12Var = j22Var.j4) != null) {
                                    x12Var.J(i);
                                    break;
                                } else {
                                    j22Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                kqaVar.U(j22Var.o2, j22Var.w2);
                                break;
                            }
                        } else {
                            r7 r7Var = j22Var.u2;
                            if (r7Var != null) {
                                r7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        j22Var.s2.callOnClick();
                        break;
                    }
                } else {
                    kqaVar.U(j22Var.l2, j22Var.q2);
                    break;
                }
                break;
        }
    }
}
