// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg4 b;

    public /* synthetic */ cg4(eg4 eg4Var, byte b) {
        this.a = b;
        this.b = eg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eg4 eg4Var = this.b;
        switch (b) {
            case 0:
                eg4Var.d();
                break;
            case 1:
                eg4Var.a();
                break;
            default:
                eg4Var.b(eg4Var.E);
                break;
        }
    }
}
