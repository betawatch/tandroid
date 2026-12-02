// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr9 b;

    public /* synthetic */ pr9(rr9 rr9Var, byte b) {
        this.a = b;
        this.b = rr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rr9 rr9Var = this.b;
        switch (b) {
            case 0:
                rr9Var.g(false);
                break;
            default:
                or7.f(rr9Var.c).k(or7.h5, new Object[0]);
                break;
        }
    }
}
