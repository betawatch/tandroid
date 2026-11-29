// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo8 b;

    public /* synthetic */ ho8(jo8 jo8Var, byte b) {
        this.a = b;
        this.b = jo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jo8 jo8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + jo8Var.M2;
                bl3 bl3Var = new bl3(te4.j(3, "onlySelect", "dialogsType", true));
                bl3Var.E2 = new va8(jo8Var, str, (byte) 9);
                jo8Var.r1.presentFragment(bl3Var);
                jo8Var.dismiss();
                break;
            default:
                wn8 wn8Var = new wn8(jo8Var.r1, aec.t0, null, null, null, jo8Var.J0);
                wn8Var.E2 = true;
                wn8Var.F2 = true;
                wn8Var.X1 = true;
                jo8Var.r1.showDialog(wn8Var);
                break;
        }
    }
}
