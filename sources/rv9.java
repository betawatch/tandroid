// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv9 b;

    public /* synthetic */ rv9(tv9 tv9Var, byte b) {
        this.a = b;
        this.b = tv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tv9 tv9Var = this.b;
        switch (b) {
            case 0:
                tv9Var.g(false);
                break;
            default:
                rv7.f(tv9Var.c).k(rv7.j5, new Object[0]);
                break;
        }
    }
}
