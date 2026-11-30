// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj6 b;

    public /* synthetic */ pj6(zj6 zj6Var, byte b) {
        this.a = b;
        this.b = zj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                wj6 wj6Var = zj6Var.a;
                ak6 ak6Var = zj6Var.h0;
                wj6 wj6Var2 = zj6Var.b;
                if (wj6Var2 != null) {
                    if (ak6Var.d0) {
                        wj6Var.clearFocus();
                        wj6Var2.clearFocus();
                    } else if (wj6Var.length() != 0) {
                        wj6Var2.requestFocus();
                        if (!zj6Var.U) {
                            wj6Var2.setSelection(wj6Var2.length());
                        }
                        ak6Var.L1(wj6Var2);
                    } else {
                        wj6Var.requestFocus();
                        ak6Var.L1(wj6Var);
                    }
                }
                if (ak6Var.G == 0) {
                    zj6Var.s();
                    break;
                }
                break;
            case 1:
                zj6Var.postDelayed(new pj6(zj6Var, (byte) 2), 200L);
                break;
            case 2:
                zj6Var.h(null);
                break;
            case 3:
                zj6Var.t(true);
                break;
            default:
                zj6Var.h0.L1(zj6Var.b);
                break;
        }
    }
}
