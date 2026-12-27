// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e42 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ e42(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override // d6
    public final void b(int i) {
        h42 h42Var;
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                h42 h42Var2 = t42Var.K1;
                if (i != -1) {
                    h42Var2.I(i);
                    break;
                } else if (!h42Var2.s()) {
                    t42Var.dismiss();
                    break;
                }
                break;
            default:
                n4b n4bVar = t42Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (h42Var = t42Var.m4) != null) {
                                    h42Var.I(i);
                                    break;
                                } else {
                                    t42Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                n4bVar.U(t42Var.r2, t42Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = t42Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        t42Var.v2.callOnClick();
                        break;
                    }
                } else {
                    n4bVar.U(t42Var.o2, t42Var.t2);
                    break;
                }
                break;
        }
    }
}
