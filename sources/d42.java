// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d42 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ d42(s42 s42Var, byte b) {
        this.a = b;
        this.b = s42Var;
    }

    @Override // d6
    public final void b(int i) {
        g42 g42Var;
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                g42 g42Var2 = s42Var.K1;
                if (i != -1) {
                    g42Var2.I(i);
                    break;
                } else if (!g42Var2.s()) {
                    s42Var.dismiss();
                    break;
                }
                break;
            default:
                o3b o3bVar = s42Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (g42Var = s42Var.m4) != null) {
                                    g42Var.I(i);
                                    break;
                                } else {
                                    s42Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                o3bVar.U(s42Var.r2, s42Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = s42Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        s42Var.v2.callOnClick();
                        break;
                    }
                } else {
                    o3bVar.U(s42Var.o2, s42Var.t2);
                    break;
                }
                break;
        }
    }
}
