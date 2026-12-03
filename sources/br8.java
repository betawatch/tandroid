// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class br8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr8 b;

    public /* synthetic */ br8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + dr8Var.I2;
                sl3 sl3Var = new sl3(en4.j(3, "onlySelect", "dialogsType", true));
                sl3Var.E2 = new md8(dr8Var, str, (byte) 9);
                dr8Var.n1.presentFragment(sl3Var);
                dr8Var.dismiss();
                break;
            default:
                qq8 qq8Var = new qq8(dr8Var.n1, ygc.t0, null, null, null, dr8Var.H0);
                qq8Var.A2 = true;
                qq8Var.B2 = true;
                qq8Var.T1 = true;
                dr8Var.n1.showDialog(qq8Var);
                break;
        }
    }
}
