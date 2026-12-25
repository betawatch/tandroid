// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j42 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y42 b;

    public /* synthetic */ j42(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override // d6
    public final void b(int i) {
        m42 m42Var;
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                m42 m42Var2 = y42Var.K1;
                if (i != -1) {
                    m42Var2.J(i);
                    break;
                } else if (!m42Var2.s()) {
                    y42Var.dismiss();
                    break;
                }
                break;
            default:
                v3b v3bVar = y42Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (m42Var = y42Var.m4) != null) {
                                    m42Var.J(i);
                                    break;
                                } else {
                                    y42Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                v3bVar.U(y42Var.r2, y42Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = y42Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        y42Var.v2.callOnClick();
                        break;
                    }
                } else {
                    v3bVar.U(y42Var.o2, y42Var.t2);
                    break;
                }
                break;
        }
    }
}
