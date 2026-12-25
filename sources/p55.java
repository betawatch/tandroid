// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r55 b;

    public /* synthetic */ p55(r55 r55Var, byte b) {
        this.a = b;
        this.b = r55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r55 r55Var = this.b;
        switch (b) {
            case 0:
                r55Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + r55Var.h;
                eq3 eq3Var = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                eq3Var.H2 = new v44(r55Var, str, (byte) 6);
                r55Var.e.presentFragment(eq3Var);
                ((s55) r55Var).r.dismiss();
                break;
        }
    }
}
