// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu8 b;

    public /* synthetic */ ru8(tu8 tu8Var, byte b) {
        this.a = b;
        this.b = tu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu8 tu8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + tu8Var.I2;
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new qe8(tu8Var, str, (byte) 11);
                tu8Var.n1.presentFragment(om3Var);
                tu8Var.dismiss();
                break;
            default:
                fu8 fu8Var = new fu8(tu8Var.n1, glc.t0, null, null, null, tu8Var.H0);
                fu8Var.A2 = true;
                fu8Var.B2 = true;
                fu8Var.T1 = true;
                tu8Var.n1.showDialog(fu8Var);
                break;
        }
    }
}
