// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa2 b;

    public /* synthetic */ ga2(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.h.requestFocus();
                break;
            case 1:
                oa2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                oa2Var.finishFragment();
                break;
            case 3:
                if (oa2Var.Q && !oa2Var.P) {
                    oa2Var.P = true;
                    ru7.e().k(101, 512);
                    oa2Var.c.setVisibility(0);
                    oa2Var.c.setLayerType(2, null);
                    oa2Var.k0(oa2Var.R.e);
                    oa2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                v11.u(oa2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                v11.u(oa2Var.getParentActivity(), jh6.M0(2131752375, null));
                break;
            default:
                oa2Var.f0(false);
                break;
        }
    }
}
