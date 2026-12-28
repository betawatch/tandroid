// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x39 b;
    public final /* synthetic */ int c;

    public /* synthetic */ u39(x39 x39Var, int i, byte b) {
        this.a = b;
        this.b = x39Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x39 x39Var = this.b;
        switch (b) {
            case 0:
                x39Var.b.f(i, x39Var.d.i(i));
                break;
            default:
                x39Var.b.f(i, x39Var.d.i(i));
                break;
        }
    }
}
