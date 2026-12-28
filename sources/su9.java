// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class su9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu9 b;

    public /* synthetic */ su9(uu9 uu9Var, byte b) {
        this.a = b;
        this.b = uu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uu9 uu9Var = this.b;
        switch (b) {
            case 0:
                uu9Var.g(false);
                break;
            default:
                yv7.f(uu9Var.c).k(yv7.n5, new Object[0]);
                break;
        }
    }
}
