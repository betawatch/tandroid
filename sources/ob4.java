// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb4 b;

    public /* synthetic */ ob4(tb4 tb4Var, byte b) {
        this.a = b;
        this.b = tb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        tb4 tb4Var = this.b;
        switch (b) {
            case 0:
                tb4Var.U = false;
                tb4Var.T = true;
                tb4Var.g();
                break;
            default:
                tb4Var.post(new ob4(tb4Var, b2));
                break;
        }
    }
}
