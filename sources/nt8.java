// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt8 b;

    public /* synthetic */ nt8(pt8 pt8Var, byte b) {
        this.a = b;
        this.b = pt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pt8 pt8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + pt8Var.I2;
                am3 am3Var = new am3(ah4.j(3, "onlySelect", "dialogsType", true));
                am3Var.E2 = new ld8(pt8Var, str, (byte) 10);
                pt8Var.n1.presentFragment(am3Var);
                pt8Var.dismiss();
                break;
            default:
                bt8 bt8Var = new bt8(pt8Var.n1, djc.t0, null, null, null, pt8Var.H0);
                bt8Var.A2 = true;
                bt8Var.B2 = true;
                bt8Var.T1 = true;
                pt8Var.n1.showDialog(bt8Var);
                break;
        }
    }
}
