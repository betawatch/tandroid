// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o21 b;

    public /* synthetic */ i31(o21 o21Var, byte b) {
        this.a = b;
        this.b = o21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o21 o21Var = this.b;
        switch (b) {
            case 0:
                o21Var.performHapticFeedback(3, 2);
                break;
            default:
                o21Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
