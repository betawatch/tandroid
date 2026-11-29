// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class or9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ or9(bs9 bs9Var, Exception exc, byte b) {
        this.a = b;
        this.b = bs9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                bs9Var.h(exc);
                break;
            case 1:
                bs9Var.h(exc);
                break;
            case 2:
                bs9Var.h(exc);
                break;
            default:
                bs9Var.h(exc);
                break;
        }
    }
}
