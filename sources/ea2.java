// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                ma2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                ma2Var.finishFragment();
                break;
            case 3:
                if (ma2Var.Q && !ma2Var.P) {
                    ma2Var.P = true;
                    yt7.e().k(101, 512);
                    ma2Var.c.setVisibility(0);
                    ma2Var.c.setLayerType(2, null);
                    ma2Var.j0(ma2Var.R.e);
                    ma2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                q11.u(ma2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                q11.u(ma2Var.getParentActivity(), fg6.M0(2131752374, null));
                break;
            default:
                ma2Var.e0(false);
                break;
        }
    }
}
