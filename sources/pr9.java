// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
