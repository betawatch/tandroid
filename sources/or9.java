// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class or9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qr9 b;

    public /* synthetic */ or9(qr9 qr9Var, byte b) {
        this.a = b;
        this.b = qr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qr9 qr9Var = this.b;
        switch (b) {
            case 0:
                qr9Var.g(false);
                break;
            default:
                nr7.f(qr9Var.c).k(nr7.h5, new Object[0]);
                break;
        }
    }
}
