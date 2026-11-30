// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a92 b;

    public /* synthetic */ s82(a92 a92Var, byte b) {
        this.a = b;
        this.b = a92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a92 a92Var = this.b;
        switch (b) {
            case 0:
                a92Var.h.requestFocus();
                break;
            case 1:
                a92Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                a92Var.finishFragment();
                break;
            case 3:
                if (a92Var.Q && !a92Var.P) {
                    a92Var.P = true;
                    lq7.e().k(99, 512);
                    a92Var.c.setVisibility(0);
                    a92Var.c.setLayerType(2, null);
                    a92Var.i0(a92Var.R.e);
                    a92Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                n01.u(a92Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                n01.u(a92Var.getParentActivity(), xd6.M0(2131752373, null));
                break;
            default:
                a92Var.d0(false);
                break;
        }
    }
}
