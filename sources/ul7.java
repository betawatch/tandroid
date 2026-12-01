// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm7 b;

    public /* synthetic */ ul7(bm7 bm7Var, byte b) {
        this.a = b;
        this.b = bm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bm7 bm7Var = this.b;
        switch (b) {
            case 0:
                bm7Var.dismiss();
                break;
            case 1:
                bm7Var.W0(true, false);
                break;
            default:
                bm7Var.W0(true, false);
                break;
        }
    }
}
