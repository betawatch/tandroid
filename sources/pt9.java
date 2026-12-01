// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ pt9(cu9 cu9Var, Exception exc, byte b) {
        this.a = b;
        this.b = cu9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        cu9 cu9Var = this.b;
        switch (b) {
            case 0:
                cu9Var.h(exc);
                break;
            case 1:
                cu9Var.h(exc);
                break;
            case 2:
                cu9Var.h(exc);
                break;
            default:
                cu9Var.h(exc);
                break;
        }
    }
}
