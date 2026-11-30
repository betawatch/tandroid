// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la4 b;

    public /* synthetic */ ba4(la4 la4Var, byte b) {
        this.a = b;
        this.b = la4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        la4 la4Var = this.b;
        switch (b) {
            case 0:
                la4Var.t();
                break;
            default:
                la4Var.requestLayout();
                break;
        }
    }
}
