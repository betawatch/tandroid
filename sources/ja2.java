// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                    uv7.e().k(101, 512);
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
                v11.u(ra2Var.getParentActivity(), ki6.M0(2131752375, null));
                break;
            default:
                ra2Var.f0(false);
                break;
        }
    }
}
