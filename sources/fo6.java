// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo6 b;

    public /* synthetic */ fo6(oo6 oo6Var, byte b) {
        this.a = b;
        this.b = oo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oo6 oo6Var = this.b;
        switch (b) {
            case 0:
                mo6 mo6Var = oo6Var.a;
                po6 po6Var = oo6Var.m0;
                mo6 mo6Var2 = oo6Var.b;
                if (mo6Var2 != null) {
                    if (po6Var.g0) {
                        mo6Var.clearFocus();
                        mo6Var2.clearFocus();
                    } else if (mo6Var.length() != 0) {
                        mo6Var2.requestFocus();
                        if (!oo6Var.c0) {
                            mo6Var2.setSelection(mo6Var2.length());
                        }
                        po6Var.d2(mo6Var2);
                    } else {
                        mo6Var.requestFocus();
                        po6Var.d2(mo6Var);
                    }
                }
                if (po6Var.J == 0) {
                    oo6Var.t();
                    break;
                }
                break;
            case 1:
                oo6Var.postDelayed(new fo6(oo6Var, (byte) 2), 200L);
                break;
            case 2:
                oo6Var.h(null);
                break;
            case 3:
                oo6Var.m0.d2(oo6Var.b);
                break;
            case 4:
                oo6Var.R = true;
                oo6Var.h(null);
                break;
            default:
                oo6Var.u(true);
                break;
        }
    }
}
