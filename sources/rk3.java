// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk3 b;

    public /* synthetic */ rk3(wk3 wk3Var, byte b) {
        this.a = b;
        this.b = wk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk3 wk3Var = this.b;
        switch (b) {
            case 0:
                wk3Var.X(false);
                break;
            default:
                wk3Var.O(true);
                break;
        }
    }
}
