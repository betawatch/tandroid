// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg9 b;

    public /* synthetic */ ug9(wg9 wg9Var, byte b) {
        this.a = b;
        this.b = wg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg9 wg9Var = this.b;
        switch (b) {
            case 0:
                int i = wg9Var.a;
                xg9 xg9Var = wg9Var.w;
                if (i != 0) {
                    xg9Var.onBackPressed();
                    break;
                } else {
                    xg9Var.dismiss();
                    break;
                }
            default:
                ol.F3(wg9Var.n.d);
                break;
        }
    }
}
