// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i22 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ i22(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // c6
    public final void b(int i) {
        k22 k22Var;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                k22 k22Var2 = w22Var.K1;
                if (i != -1) {
                    k22Var2.J(i);
                    break;
                } else if (!k22Var2.s()) {
                    w22Var.dismiss();
                    break;
                }
                break;
            default:
                gva gvaVar = w22Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (k22Var = w22Var.m4) != null) {
                                    k22Var.J(i);
                                    break;
                                } else {
                                    w22Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                gvaVar.U(w22Var.r2, w22Var.z2);
                                break;
                            }
                        } else {
                            r7 r7Var = w22Var.x2;
                            if (r7Var != null) {
                                r7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        w22Var.v2.callOnClick();
                        break;
                    }
                } else {
                    gvaVar.U(w22Var.o2, w22Var.t2);
                    break;
                }
                break;
        }
    }
}
