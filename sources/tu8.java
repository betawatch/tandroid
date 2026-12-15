// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu8 b;

    public /* synthetic */ tu8(vu8 vu8Var, byte b) {
        this.a = b;
        this.b = vu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vu8 vu8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + vu8Var.I2;
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new se8(vu8Var, str, (byte) 11);
                vu8Var.n1.presentFragment(om3Var);
                vu8Var.dismiss();
                break;
            default:
                hu8 hu8Var = new hu8(vu8Var.n1, ilc.t0, null, null, null, vu8Var.H0);
                hu8Var.A2 = true;
                hu8Var.B2 = true;
                hu8Var.T1 = true;
                vu8Var.n1.showDialog(hu8Var);
                break;
        }
    }
}
