// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc2 b;

    public /* synthetic */ fc2(nc2 nc2Var, byte b) {
        this.a = b;
        this.b = nc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nc2 nc2Var = this.b;
        switch (b) {
            case 0:
                nc2Var.h.requestFocus();
                break;
            case 1:
                nc2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                nc2Var.finishFragment();
                break;
            case 3:
                if (nc2Var.T && !nc2Var.S) {
                    nc2Var.S = true;
                    e38.e().k(101, 512);
                    nc2Var.c.setVisibility(0);
                    nc2Var.c.setLayerType(2, null);
                    nc2Var.r0(nc2Var.U.e);
                    nc2Var.U.a(true, true);
                    break;
                }
                break;
            case 4:
                g31.u(nc2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                g31.u(nc2Var.getParentActivity(), qo6.M0(2131752340, null));
                break;
            default:
                nc2Var.m0(false);
                break;
        }
    }
}
