// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ bx9(ox9 ox9Var, Exception exc, byte b) {
        this.a = b;
        this.b = ox9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ox9 ox9Var = this.b;
        switch (b) {
            case 0:
                ox9Var.l(exc);
                break;
            case 1:
                ox9Var.l(exc);
                break;
            case 2:
                ox9Var.l(exc);
                break;
            default:
                ox9Var.l(exc);
                break;
        }
    }
}
