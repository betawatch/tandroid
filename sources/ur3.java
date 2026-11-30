// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ur3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr3 b;
    public final /* synthetic */ xr3 c;

    public /* synthetic */ ur3(wr3 wr3Var, xr3 xr3Var, byte b) {
        this.a = b;
        this.b = wr3Var;
        this.c = xr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xr3 xr3Var = this.c;
        wr3 wr3Var = this.b;
        switch (b) {
            case 0:
                xr3Var.I(wr3Var.a, wr3Var.b);
                break;
            default:
                xr3Var.y(wr3Var.a, wr3Var.b);
                break;
        }
    }
}
