// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la2 b;

    public /* synthetic */ da2(la2 la2Var, byte b) {
        this.a = b;
        this.b = la2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        la2 la2Var = this.b;
        switch (b) {
            case 0:
                la2Var.h.requestFocus();
                break;
            case 1:
                la2Var.m0(false);
                break;
            case 2:
                la2Var.h.setFocusableInTouchMode(true);
                break;
            case 3:
                la2Var.finishFragment();
                break;
            case 4:
                if (la2Var.T && !la2Var.S) {
                    la2Var.S = true;
                    yv7.e().k(101, 512);
                    la2Var.c.setVisibility(0);
                    la2Var.c.setLayerType(2, null);
                    la2Var.r0(la2Var.U.e);
                    la2Var.U.a(true, true);
                    break;
                }
                break;
            case 5:
                e21.u(la2Var.getParentActivity(), "https://t.me/stickers");
                break;
            default:
                e21.u(la2Var.getParentActivity(), ki6.M0(2131752340, null));
                break;
        }
    }
}
