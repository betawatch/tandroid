// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w92 b;

    public /* synthetic */ o92(w92 w92Var, byte b) {
        this.a = b;
        this.b = w92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w92 w92Var = this.b;
        switch (b) {
            case 0:
                w92Var.h.requestFocus();
                break;
            case 1:
                w92Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                w92Var.finishFragment();
                break;
            case 3:
                if (w92Var.Q && !w92Var.P) {
                    w92Var.P = true;
                    op7.e().k(99, 512);
                    w92Var.c.setVisibility(0);
                    w92Var.c.setLayerType(2, null);
                    w92Var.j0(w92Var.R.e);
                    w92Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                m11.u(w92Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                m11.u(w92Var.getParentActivity(), nd6.M0(2131752349, null));
                break;
            default:
                w92Var.e0(false);
                break;
        }
    }
}
