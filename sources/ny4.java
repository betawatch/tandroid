// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ny4(py4 py4Var, boolean z, byte b) {
        this.a = b;
        this.b = py4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        py4 py4Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    py4Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    py4Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
