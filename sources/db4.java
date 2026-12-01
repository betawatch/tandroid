// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb4 b;

    public /* synthetic */ db4(nb4 nb4Var, byte b) {
        this.a = b;
        this.b = nb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nb4 nb4Var = this.b;
        switch (b) {
            case 0:
                nb4Var.s();
                break;
            default:
                nb4Var.requestLayout();
                break;
        }
    }
}
