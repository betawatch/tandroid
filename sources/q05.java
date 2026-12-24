// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s05 b;

    public /* synthetic */ q05(s05 s05Var, byte b) {
        this.a = b;
        this.b = s05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s05 s05Var = this.b;
        switch (b) {
            case 0:
                s05Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + s05Var.h;
                om3 om3Var = new om3(ho4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new t64(s05Var, str, (byte) 5);
                s05Var.e.presentFragment(om3Var);
                ((t05) s05Var).r.dismiss();
                break;
        }
    }
}
