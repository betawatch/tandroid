// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h22 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;

    public /* synthetic */ h22(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override // c6
    public final void b(int i) {
        j22 j22Var;
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                j22 j22Var2 = v22Var.K1;
                if (i != -1) {
                    j22Var2.J(i);
                    break;
                } else if (!j22Var2.s()) {
                    v22Var.dismiss();
                    break;
                }
                break;
            default:
                mta mtaVar = v22Var.k2;
                if (i != -100) {
                    if (i != -101) {
                        if (i != -102) {
                            if (i != -103) {
                                if (i != -1 && (j22Var = v22Var.m4) != null) {
                                    j22Var.J(i);
                                    break;
                                } else {
                                    v22Var.j2.getActionBarMenuOnItemClick().b(i);
                                    break;
                                }
                            } else {
                                mtaVar.U(v22Var.r2, v22Var.z2);
                                break;
                            }
                        } else {
                            r7 r7Var = v22Var.x2;
                            if (r7Var != null) {
                                r7Var.callOnClick();
                                break;
                            }
                        }
                    } else {
                        v22Var.v2.callOnClick();
                        break;
                    }
                } else {
                    mtaVar.U(v22Var.o2, v22Var.t2);
                    break;
                }
                break;
        }
    }
}
