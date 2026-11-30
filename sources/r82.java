// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z82 b;

    public /* synthetic */ r82(z82 z82Var, byte b) {
        this.a = b;
        this.b = z82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z82 z82Var = this.b;
        switch (b) {
            case 0:
                z82Var.h.requestFocus();
                break;
            case 1:
                z82Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                z82Var.finishFragment();
                break;
            case 3:
                if (z82Var.Q && !z82Var.P) {
                    z82Var.P = true;
                    ep7.e().k(99, 512);
                    z82Var.c.setVisibility(0);
                    z82Var.c.setLayerType(2, null);
                    z82Var.h0(z82Var.R.e);
                    z82Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                n01.u(z82Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                n01.u(z82Var.getParentActivity(), sc6.M0(2131752373, null));
                break;
            default:
                z82Var.c0(false);
                break;
        }
    }
}
