// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r02 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ r02(f12 f12Var, byte b) {
        this.a = b;
        this.b = f12Var;
    }

    @Override // e6
    public final void b(int i) {
        t02 t02Var;
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                t02 t02Var2 = f12Var.K1;
                if (i != -1) {
                    t02Var2.I(i);
                    break;
                } else if (!t02Var2.s()) {
                    f12Var.dismiss();
                    break;
                }
                break;
            default:
                sja sjaVar = f12Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (t02Var = f12Var.m4) != null) {
                                    t02Var.I(i);
                                    break;
                                } else {
                                    f12Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                sjaVar.U(f12Var.r2, f12Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = f12Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        f12Var.v2.callOnClick();
                        break;
                    }
                } else {
                    sjaVar.U(f12Var.o2, f12Var.t2);
                    break;
                }
                break;
        }
    }
}
