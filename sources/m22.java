// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                    p22Var2.K(i);
                    break;
                } else if (!p22Var2.s()) {
                    b32Var.dismiss();
                    break;
                }
                break;
            default:
                bva bvaVar = b32Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (p22Var = b32Var.j4) != null) {
                                    p22Var.K(i);
                                    break;
                                } else {
                                    b32Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                bvaVar.T(b32Var.o2, b32Var.w2);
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
                    bvaVar.T(b32Var.l2, b32Var.q2);
                    break;
                }
                break;
        }
    }
}
