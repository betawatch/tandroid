// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class er7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr7 b;

    public /* synthetic */ er7(nr7 nr7Var, byte b) {
        this.a = b;
        this.b = nr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                nr7Var.c();
                break;
            case 1:
                nr7Var.getClass();
                nr7Var.i = new er7(nr7Var, (byte) 2);
                break;
            default:
                nr7Var.o();
                break;
        }
    }
}
