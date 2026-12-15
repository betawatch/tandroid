// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra2 b;

    public /* synthetic */ ja2(ra2 ra2Var, byte b) {
        this.a = b;
        this.b = ra2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ra2 ra2Var = this.b;
        switch (b) {
            case 0:
                ra2Var.h.requestFocus();
                break;
            case 1:
                ra2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                ra2Var.finishFragment();
                break;
            case 3:
                if (ra2Var.Q && !ra2Var.P) {
                    ra2Var.P = true;
                    ov7.e().k(101, 512);
                    ra2Var.c.setVisibility(0);
                    ra2Var.c.setLayerType(2, null);
                    ra2Var.k0(ra2Var.R.e);
                    ra2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                v11.u(ra2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                v11.u(ra2Var.getParentActivity(), fi6.M0(2131752375, null));
                break;
            default:
                ra2Var.f0(false);
                break;
        }
    }
}
