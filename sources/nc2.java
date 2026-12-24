// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc2 b;

    public /* synthetic */ nc2(vc2 vc2Var, byte b) {
        this.a = b;
        this.b = vc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vc2 vc2Var = this.b;
        switch (b) {
            case 0:
                vc2Var.h.requestFocus();
                break;
            case 1:
                vc2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                vc2Var.finishFragment();
                break;
            case 3:
                if (vc2Var.T && !vc2Var.S) {
                    vc2Var.S = true;
                    j38.e().k(101, 512);
                    vc2Var.c.setVisibility(0);
                    vc2Var.c.setLayerType(2, null);
                    vc2Var.q0(vc2Var.U.e);
                    vc2Var.U.a(true, true);
                    break;
                }
                break;
            case 4:
                m31.u(vc2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                m31.u(vc2Var.getParentActivity(), xo6.M0(2131752340, null));
                break;
            default:
                vc2Var.l0(false);
                break;
        }
    }
}
