// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw4 b;

    public /* synthetic */ ew4(hw4 hw4Var, byte b) {
        this.a = b;
        this.b = hw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hw4 hw4Var = this.b;
        switch (b) {
            case 0:
                hw4Var.dismiss();
                break;
            default:
                hw4Var.z0();
                break;
        }
    }
}
