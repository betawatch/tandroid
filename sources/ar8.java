// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr8 b;

    public /* synthetic */ ar8(cr8 cr8Var, byte b) {
        this.a = b;
        this.b = cr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cr8 cr8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + cr8Var.I2;
                rl3 rl3Var = new rl3(ig4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new ld8(cr8Var, str, (byte) 9);
                cr8Var.n1.presentFragment(rl3Var);
                cr8Var.dismiss();
                break;
            default:
                pq8 pq8Var = new pq8(cr8Var.n1, xgc.t0, null, null, null, cr8Var.H0);
                pq8Var.A2 = true;
                pq8Var.B2 = true;
                pq8Var.T1 = true;
                cr8Var.n1.showDialog(pq8Var);
                break;
        }
    }
}
