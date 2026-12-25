// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc2 b;

    public /* synthetic */ lc2(tc2 tc2Var, byte b) {
        this.a = b;
        this.b = tc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc2 tc2Var = this.b;
        switch (b) {
            case 0:
                tc2Var.h.requestFocus();
                break;
            case 1:
                tc2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                tc2Var.finishFragment();
                break;
            case 3:
                if (tc2Var.T && !tc2Var.S) {
                    tc2Var.S = true;
                    v28.e().k(101, 512);
                    tc2Var.c.setVisibility(0);
                    tc2Var.c.setLayerType(2, null);
                    tc2Var.q0(tc2Var.U.e);
                    tc2Var.U.a(true, true);
                    break;
                }
                break;
            case 4:
                k31.u(tc2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                k31.u(tc2Var.getParentActivity(), uo6.M0(2131752340, null));
                break;
            default:
                tc2Var.l0(false);
                break;
        }
    }
}
