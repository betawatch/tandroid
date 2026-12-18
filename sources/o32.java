// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o32 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;

    public /* synthetic */ o32(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override // d6
    public final void b(int i) {
        r32 r32Var;
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                r32 r32Var2 = d42Var.K1;
                if (i != -1) {
                    r32Var2.I(i);
                    break;
                } else if (!r32Var2.s()) {
                    d42Var.dismiss();
                    break;
                }
                break;
            default:
                z2b z2bVar = d42Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (r32Var = d42Var.m4) != null) {
                                    r32Var.I(i);
                                    break;
                                } else {
                                    d42Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                z2bVar.S(d42Var.r2, d42Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = d42Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        d42Var.v2.callOnClick();
                        break;
                    }
                } else {
                    z2bVar.S(d42Var.o2, d42Var.t2);
                    break;
                }
                break;
        }
    }
}
