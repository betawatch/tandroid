// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r77 b;

    public /* synthetic */ q77(r77 r77Var, byte b) {
        this.a = b;
        this.b = r77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r77 r77Var = this.b;
        switch (b) {
            case 0:
                if (r77Var.W != -1) {
                    lq7.f(r77Var.Y.d0.x).j(r77Var.W);
                    r77Var.W = -1;
                    break;
                }
                break;
            case 1:
                r77Var.Y.i();
                break;
            default:
                if (r77Var.W != -1) {
                    lq7.f(r77Var.Y.d0.x).j(r77Var.W);
                    r77Var.W = -1;
                    break;
                }
                break;
        }
    }
}
