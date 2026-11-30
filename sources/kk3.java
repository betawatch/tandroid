// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk3 b;

    public /* synthetic */ kk3(rk3 rk3Var, byte b) {
        this.a = b;
        this.b = rk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                for (fk3 fk3Var : rk3Var.S.f0) {
                    ((e76) fk3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                rk3Var.K();
                break;
        }
    }
}
