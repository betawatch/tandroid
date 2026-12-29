// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class mw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow9 b;

    public /* synthetic */ mw9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.g(false);
                break;
            default:
                ex7.f(ow9Var.c).k(ex7.n5, new Object[0]);
                break;
        }
    }
}
