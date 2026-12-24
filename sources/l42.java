// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l42 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;

    public /* synthetic */ l42(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override // d6
    public final void b(int i) {
        o42 o42Var;
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                o42 o42Var2 = a52Var.K1;
                if (i != -1) {
                    o42Var2.J(i);
                    break;
                } else if (!o42Var2.s()) {
                    a52Var.dismiss();
                    break;
                }
                break;
            default:
                v4b v4bVar = a52Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (o42Var = a52Var.m4) != null) {
                                    o42Var.J(i);
                                    break;
                                } else {
                                    a52Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                v4bVar.T(a52Var.r2, a52Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = a52Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        a52Var.v2.callOnClick();
                        break;
                    }
                } else {
                    v4bVar.T(a52Var.o2, a52Var.t2);
                    break;
                }
                break;
        }
    }
}
