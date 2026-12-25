// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu3 b;

    public /* synthetic */ mu3(vu3 vu3Var, byte b) {
        this.a = b;
        this.b = vu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vu3 vu3Var = this.b;
        switch (b) {
            case 0:
                vu3Var.h = true;
                vu3Var.d(null);
                break;
            case 1:
                vu3Var.d(null);
                break;
            case 2:
                vu3Var.d(null);
                break;
            default:
                vu3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
