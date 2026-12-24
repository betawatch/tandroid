// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f22 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u22 b;

    public /* synthetic */ f22(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override // d6
    public final void b(int i) {
        i22 i22Var;
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                i22 i22Var2 = u22Var.H1;
                if (i != -1) {
                    i22Var2.J(i);
                    break;
                } else if (!i22Var2.s()) {
                    u22Var.dismiss();
                    break;
                }
                break;
            default:
                dxa dxaVar = u22Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (i22Var = u22Var.j4) != null) {
                                    i22Var.J(i);
                                    break;
                                } else {
                                    u22Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                dxaVar.S(u22Var.o2, u22Var.w2);
                                break;
                            }
                        } else {
                            t7 t7Var = u22Var.u2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        u22Var.s2.callOnClick();
                        break;
                    }
                } else {
                    dxaVar.S(u22Var.l2, u22Var.q2);
                    break;
                }
                break;
        }
    }
}
