// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                gk3 gk3Var = new gk3(se4.j(3, "onlySelect", "dialogsType", true));
                gk3Var.E2 = new g44(jx4Var, str, (byte) 4);
                jx4Var.e.presentFragment(gk3Var);
                ((kx4) jx4Var).r.dismiss();
                break;
        }
    }
}
