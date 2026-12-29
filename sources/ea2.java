// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ma2 b;

    public /* synthetic */ ea2(ma2 ma2Var, byte b) {
        this.a = b;
        this.b = ma2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ma2 ma2Var = this.b;
        switch (b) {
            case 0:
                ma2Var.h.requestFocus();
                break;
            case 1:
                ma2Var.m0(false);
                break;
            case 2:
                ma2Var.h.setFocusableInTouchMode(true);
                break;
            case 3:
                ma2Var.finishFragment();
                break;
            case 4:
                if (ma2Var.T && !ma2Var.S) {
                    ma2Var.S = true;
                    ex7.e().k(101, 512);
                    ma2Var.c.setVisibility(0);
                    ma2Var.c.setLayerType(2, null);
                    ma2Var.r0(ma2Var.U.e);
                    ma2Var.U.a(true, true);
                    break;
                }
                break;
            case 5:
                f21.u(ma2Var.getParentActivity(), "https://t.me/stickers");
                break;
            default:
                f21.u(ma2Var.getParentActivity(), fj6.M0(2131752340, null));
                break;
        }
    }
}
