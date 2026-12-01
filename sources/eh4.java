// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh4 b;

    public /* synthetic */ eh4(gh4 gh4Var, byte b) {
        this.a = b;
        this.b = gh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gh4 gh4Var = this.b;
        switch (b) {
            case 0:
                gh4Var.d();
                break;
            case 1:
                gh4Var.a();
                break;
            default:
                gh4Var.b(gh4Var.E);
                break;
        }
    }
}
