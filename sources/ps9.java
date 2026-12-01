// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ps9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss9 b;

    public /* synthetic */ ps9(ss9 ss9Var, byte b) {
        this.a = b;
        this.b = ss9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss9 ss9Var = this.b;
        switch (b) {
            case 0:
                if (ss9Var.W != 0) {
                    ss9Var.V = true;
                    break;
                }
                break;
            default:
                ss9Var.c();
                break;
        }
    }
}
