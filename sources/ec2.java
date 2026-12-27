// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc2 b;

    public /* synthetic */ ec2(mc2 mc2Var, byte b) {
        this.a = b;
        this.b = mc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mc2 mc2Var = this.b;
        switch (b) {
            case 0:
                mc2Var.h.requestFocus();
                break;
            case 1:
                mc2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                mc2Var.finishFragment();
                break;
            case 3:
                if (mc2Var.T && !mc2Var.S) {
                    mc2Var.S = true;
                    q28.e().k(101, 512);
                    mc2Var.c.setVisibility(0);
                    mc2Var.c.setLayerType(2, null);
                    mc2Var.r0(mc2Var.U.e);
                    mc2Var.U.a(true, true);
                    break;
                }
                break;
            case 4:
                f31.u(mc2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                f31.u(mc2Var.getParentActivity(), oo6.M0(2131752340, null));
                break;
            default:
                mc2Var.m0(false);
                break;
        }
    }
}
