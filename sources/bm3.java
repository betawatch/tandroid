// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im3 b;

    public /* synthetic */ bm3(im3 im3Var, byte b) {
        this.a = b;
        this.b = im3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im3 im3Var = this.b;
        switch (b) {
            case 0:
                for (wl3 wl3Var : im3Var.S.f0) {
                    ((l96) wl3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                im3Var.K();
                break;
        }
    }
}
