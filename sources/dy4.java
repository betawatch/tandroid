// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy4 b;

    public /* synthetic */ dy4(fy4 fy4Var, byte b) {
        this.a = b;
        this.b = fy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fy4 fy4Var = this.b;
        switch (b) {
            case 0:
                fy4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + fy4Var.h;
                yk3 yk3Var = new yk3(nf4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new c54(fy4Var, str, (byte) 4);
                fy4Var.e.presentFragment(yk3Var);
                ((gy4) fy4Var).r.dismiss();
                break;
        }
    }
}
