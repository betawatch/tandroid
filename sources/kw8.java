// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw8 b;

    public /* synthetic */ kw8(mw8 mw8Var, byte b) {
        this.a = b;
        this.b = mw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mw8 mw8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + mw8Var.I2;
                om3 om3Var = new om3(ho4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new if8(mw8Var, str, (byte) 12);
                mw8Var.n1.presentFragment(om3Var);
                mw8Var.dismiss();
                break;
            default:
                yv8 yv8Var = new yv8(mw8Var.n1, znc.t0, null, null, null, mw8Var.H0);
                yv8Var.A2 = true;
                yv8Var.B2 = true;
                yv8Var.T1 = true;
                mw8Var.n1.showDialog(yv8Var);
                break;
        }
    }
}
