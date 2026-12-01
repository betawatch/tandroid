// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq8 b;

    public /* synthetic */ lq8(nq8 nq8Var, byte b) {
        this.a = b;
        this.b = nq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nq8 nq8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + nq8Var.I2;
                yk3 yk3Var = new yk3(of4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new vc8(nq8Var, str, (byte) 9);
                nq8Var.n1.presentFragment(yk3Var);
                nq8Var.dismiss();
                break;
            default:
                aq8 aq8Var = new aq8(nq8Var.n1, bgc.t0, null, null, null, nq8Var.H0);
                aq8Var.A2 = true;
                aq8Var.B2 = true;
                aq8Var.T1 = true;
                nq8Var.n1.showDialog(aq8Var);
                break;
        }
    }
}
