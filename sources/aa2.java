// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia2 b;

    public /* synthetic */ aa2(ia2 ia2Var, byte b) {
        this.a = b;
        this.b = ia2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ia2 ia2Var = this.b;
        switch (b) {
            case 0:
                ia2Var.h.requestFocus();
                break;
            case 1:
                ia2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                ia2Var.finishFragment();
                break;
            case 3:
                if (ia2Var.Q && !ia2Var.P) {
                    ia2Var.P = true;
                    es7.e().k(99, 512);
                    ia2Var.c.setVisibility(0);
                    ia2Var.c.setLayerType(2, null);
                    ia2Var.j0(ia2Var.R.e);
                    ia2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                l11.u(ia2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                l11.u(ia2Var.getParentActivity(), qf6.M0(2131752373, null));
                break;
            default:
                ia2Var.e0(false);
                break;
        }
    }
}
