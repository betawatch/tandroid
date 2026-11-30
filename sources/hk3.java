// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk3 b;

    public /* synthetic */ hk3(pk3 pk3Var, byte b) {
        this.a = b;
        this.b = pk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                for (ck3 ck3Var : pk3Var.S.f0) {
                    ((a66) ck3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                pk3Var.K();
                break;
        }
    }
}
