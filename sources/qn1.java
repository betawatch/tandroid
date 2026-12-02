// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements oi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ qn1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // oi7
    public final void a(int i) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && i > 0) {
                    p31.b0(ov1Var).m(o31.r, i, 0, 0, ov1Var.Da).j();
                    break;
                }
                break;
            case 1:
                ov1 ov1Var2 = this.b;
                if (i != 0) {
                    ov1Var2.K(i, 0, 0, 0, false, true);
                    break;
                } else {
                    ov1Var2.E6 = false;
                    ov1Var2.W9();
                    break;
                }
            default:
                if (i != 0) {
                    ov1Var.finishFragment();
                    break;
                } else {
                    ov1Var.yd(true);
                    break;
                }
        }
    }
}
