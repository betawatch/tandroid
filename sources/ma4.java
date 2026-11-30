// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra4 b;

    public /* synthetic */ ma4(ra4 ra4Var, byte b) {
        this.a = b;
        this.b = ra4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ra4 ra4Var = this.b;
        switch (b) {
            case 0:
                ra4Var.U = false;
                ra4Var.T = true;
                ra4Var.g();
                break;
            default:
                ra4Var.post(new ma4(ra4Var, b2));
                break;
        }
    }
}
