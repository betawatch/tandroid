// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq9 b;

    public /* synthetic */ lq9(nq9 nq9Var, byte b) {
        this.a = b;
        this.b = nq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nq9 nq9Var = this.b;
        switch (b) {
            case 0:
                nq9Var.g(false);
                break;
            default:
                lq7.f(nq9Var.c).k(lq7.h5, new Object[0]);
                break;
        }
    }
}
