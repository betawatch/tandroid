// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q22 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ q22(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override // d6
    public final void b(int i) {
        t22 t22Var;
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                t22 t22Var2 = f32Var.H1;
                if (i != -1) {
                    t22Var2.J(i);
                    break;
                } else if (!t22Var2.r()) {
                    f32Var.dismiss();
                    break;
                }
                break;
            default:
                xta xtaVar = f32Var.h2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (t22Var = f32Var.j4) != null) {
                                    t22Var.J(i);
                                    break;
                                } else {
                                    f32Var.g2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                xtaVar.T(f32Var.o2, f32Var.w2);
                                break;
                            }
                        } else {
                            t7 t7Var = f32Var.u2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        f32Var.s2.callOnClick();
                        break;
                    }
                } else {
                    xtaVar.T(f32Var.l2, f32Var.q2);
                    break;
                }
                break;
        }
    }
}
