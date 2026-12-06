// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz4 b;

    public /* synthetic */ nz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                pz4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + pz4Var.h;
                xl3 xl3Var = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                xl3Var.E2 = new c64(pz4Var, str, (byte) 4);
                pz4Var.e.presentFragment(xl3Var);
                ((qz4) pz4Var).r.dismiss();
                break;
        }
    }
}
