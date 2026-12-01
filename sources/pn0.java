// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo0 b;

    public /* synthetic */ pn0(eo0 eo0Var, byte b) {
        this.a = b;
        this.b = eo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eo0 eo0Var = this.b;
        switch (b) {
            case 0:
                eo0Var.a(null);
                break;
            default:
                gl.d3(new pn0(eo0Var, (byte) 0));
                break;
        }
    }
}
