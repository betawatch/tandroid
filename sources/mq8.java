// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq8 b;

    public /* synthetic */ mq8(oq8 oq8Var, byte b) {
        this.a = b;
        this.b = oq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oq8 oq8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + oq8Var.I2;
                yk3 yk3Var = new yk3(nf4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new wc8(oq8Var, str, (byte) 9);
                oq8Var.n1.presentFragment(yk3Var);
                oq8Var.dismiss();
                break;
            default:
                bq8 bq8Var = new bq8(oq8Var.n1, dgc.t0, null, null, null, oq8Var.H0);
                bq8Var.A2 = true;
                bq8Var.B2 = true;
                bq8Var.T1 = true;
                oq8Var.n1.showDialog(bq8Var);
                break;
        }
    }
}
