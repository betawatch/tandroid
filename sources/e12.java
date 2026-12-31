// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e12 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ e12(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // e6
    public final void b(int i) {
        g12 g12Var;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                g12 g12Var2 = s12Var.K1;
                if (i != -1) {
                    g12Var2.I(i);
                    break;
                } else if (!g12Var2.s()) {
                    s12Var.dismiss();
                    break;
                }
                break;
            default:
                poa poaVar = s12Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (g12Var = s12Var.m4) != null) {
                                    g12Var.I(i);
                                    break;
                                } else {
                                    s12Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                poaVar.U(s12Var.r2, s12Var.z2);
                                break;
                            }
                        } else {
                            t7 t7Var = s12Var.x2;
                            if (t7Var != null) {
                                t7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        s12Var.v2.callOnClick();
                        break;
                    }
                } else {
                    poaVar.U(s12Var.o2, s12Var.t2);
                    break;
                }
                break;
        }
    }
}
