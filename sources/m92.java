// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ m92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.h.requestFocus();
                break;
            case 1:
                u92Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                u92Var.finishFragment();
                break;
            case 3:
                if (u92Var.Q && !u92Var.P) {
                    u92Var.P = true;
                    or7.e().k(99, 512);
                    u92Var.c.setVisibility(0);
                    u92Var.c.setLayerType(2, null);
                    u92Var.j0(u92Var.R.e);
                    u92Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                y01.u(u92Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                y01.u(u92Var.getParentActivity(), ue6.M0(2131752373, null));
                break;
            default:
                u92Var.e0(false);
                break;
        }
    }
}
