// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp3 b;

    public /* synthetic */ ap3(jp3 jp3Var, byte b) {
        this.a = b;
        this.b = jp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp3 jp3Var = this.b;
        switch (b) {
            case 0:
                jp3Var.d(null);
                break;
            case 1:
                jp3Var.g = true;
                jp3Var.d(null);
                break;
            case 2:
                jp3Var.d(null);
                break;
            default:
                jp3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
