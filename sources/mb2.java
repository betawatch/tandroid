// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub2 b;

    public /* synthetic */ mb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                ub2Var.h.requestFocus();
                break;
            case 1:
                ub2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                ub2Var.finishFragment();
                break;
            case 3:
                if (ub2Var.T && !ub2Var.S) {
                    ub2Var.S = true;
                    v18.e().k(101, 512);
                    ub2Var.c.setVisibility(0);
                    ub2Var.c.setLayerType(2, null);
                    ub2Var.q0(ub2Var.U.e);
                    ub2Var.U.a(true, true);
                    break;
                }
                break;
            case 4:
                l21.u(ub2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                l21.u(ub2Var.getParentActivity(), on6.M0(2131752375, null));
                break;
            default:
                ub2Var.l0(false);
                break;
        }
    }
}
