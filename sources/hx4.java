// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx4 b;

    public /* synthetic */ hx4(jx4 jx4Var, byte b) {
        this.a = b;
        this.b = jx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                jx4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + jx4Var.h;
                bl3 bl3Var = new bl3(te4.j(3, "onlySelect", "dialogsType", true));
                bl3Var.E2 = new z44(jx4Var, str, (byte) 4);
                jx4Var.e.presentFragment(bl3Var);
                ((kx4) jx4Var).r.dismiss();
                break;
        }
    }
}
