// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts8 b;

    public /* synthetic */ rs8(ts8 ts8Var, byte b) {
        this.a = b;
        this.b = ts8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ts8 ts8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + ts8Var.I2;
                xl3 xl3Var = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                xl3Var.E2 = new bf8(ts8Var, str, (byte) 9);
                ts8Var.n1.presentFragment(xl3Var);
                ts8Var.dismiss();
                break;
            default:
                gs8 gs8Var = new gs8(ts8Var.n1, uic.t0, null, null, null, ts8Var.H0);
                gs8Var.A2 = true;
                gs8Var.B2 = true;
                gs8Var.T1 = true;
                ts8Var.n1.showDialog(gs8Var);
                break;
        }
    }
}
