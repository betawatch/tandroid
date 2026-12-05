// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h22 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ h22(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // d6
    public final void b(int i) {
        k22 k22Var;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                k22 k22Var2 = w22Var.H1;
                if (i != -1) {
                    k22Var2.I(i);
                    break;
                } else if (!k22Var2.r()) {
                    w22Var.dismiss();
                    break;
                }
                break;
            default:
                nsa nsaVar = w22Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (k22Var = w22Var.j4) != null) {
                                    k22Var.I(i);
                                    break;
                                } else {
                                    w22Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                nsaVar.T(w22Var.o2, w22Var.w2);
                                break;
                            }
                        } else {
                            s7 s7Var = w22Var.u2;
                            if (s7Var != null) {
                                s7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        w22Var.s2.callOnClick();
                        break;
                    }
                } else {
                    nsaVar.T(w22Var.l2, w22Var.q2);
                    break;
                }
                break;
        }
    }
}
