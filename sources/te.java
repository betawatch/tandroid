// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni7 b;

    public /* synthetic */ te(ni7 ni7Var, byte b) {
        this.a = b;
        this.b = ni7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni7 ni7Var = this.b;
        switch (b) {
            case 0:
                ni7Var.i(false);
                break;
            case 1:
                ni7Var.i(false);
                break;
            default:
                ni7Var.i(true);
                break;
        }
    }
}
