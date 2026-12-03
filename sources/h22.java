// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    k22Var2.J(i);
                    break;
                } else if (!k22Var2.r()) {
                    w22Var.dismiss();
                    break;
                }
                break;
            default:
                bra braVar = w22Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (k22Var = w22Var.j4) != null) {
                                    k22Var.J(i);
                                    break;
                                } else {
                                    w22Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                braVar.U(w22Var.o2, w22Var.w2);
                                break;
                            }
                        } else {
                            r7 r7Var = w22Var.u2;
                            if (r7Var != null) {
                                r7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        w22Var.s2.callOnClick();
                        break;
                    }
                } else {
                    braVar.U(w22Var.l2, w22Var.q2);
                    break;
                }
                break;
        }
    }
}
