// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa2 b;

    public /* synthetic */ ia2(qa2 qa2Var, byte b) {
        this.a = b;
        this.b = qa2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qa2 qa2Var = this.b;
        switch (b) {
            case 0:
                qa2Var.h.requestFocus();
                break;
            case 1:
                qa2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                qa2Var.finishFragment();
                break;
            case 3:
                if (qa2Var.Q && !qa2Var.P) {
                    qa2Var.P = true;
                    dv7.e().k(101, 512);
                    qa2Var.c.setVisibility(0);
                    qa2Var.c.setLayerType(2, null);
                    qa2Var.j0(qa2Var.R.e);
                    qa2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                v11.u(qa2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                v11.u(qa2Var.getParentActivity(), kh6.M0(2131752374, null));
                break;
            default:
                qa2Var.e0(false);
                break;
        }
    }
}
