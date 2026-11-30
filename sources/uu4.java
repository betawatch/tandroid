// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu4 b;

    public /* synthetic */ uu4(xu4 xu4Var, byte b) {
        this.a = b;
        this.b = xu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xu4 xu4Var = this.b;
        switch (b) {
            case 0:
                xu4Var.dismiss();
                break;
            default:
                xu4Var.F0();
                break;
        }
    }
}
