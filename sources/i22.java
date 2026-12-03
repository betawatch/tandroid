// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i22 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    public /* synthetic */ i22(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override // d6
    public final void b(int i) {
        l22 l22Var;
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                l22 l22Var2 = x22Var.H1;
                if (i != -1) {
                    l22Var2.J(i);
                    break;
                } else if (!l22Var2.r()) {
                    x22Var.dismiss();
                    break;
                }
                break;
            default:
                bra braVar = x22Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (l22Var = x22Var.j4) != null) {
                                    l22Var.J(i);
                                    break;
                                } else {
                                    x22Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                braVar.T(x22Var.o2, x22Var.w2);
                                break;
                            }
                        } else {
                            r7 r7Var = x22Var.u2;
                            if (r7Var != null) {
                                r7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        x22Var.s2.callOnClick();
                        break;
                    }
                } else {
                    braVar.T(x22Var.l2, x22Var.q2);
                    break;
                }
                break;
        }
    }
}
