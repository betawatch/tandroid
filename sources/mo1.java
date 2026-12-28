// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ mo1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // ql7
    public final void a(int i) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null && i > 0) {
                    u41.b0(yv1Var).m(t41.r, i, 0, 0, yv1Var.Na).j();
                    break;
                }
                break;
            case 1:
                yv1 yv1Var2 = this.b;
                if (i != 0) {
                    yv1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    yv1Var2.J6 = false;
                    yv1Var2.ha();
                    break;
                }
            default:
                if (i != 0) {
                    yv1Var.finishFragment();
                    break;
                } else {
                    yv1Var.Sd(true);
                    break;
                }
        }
    }
}
