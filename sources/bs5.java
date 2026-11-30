// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es5 b;

    public /* synthetic */ bs5(es5 es5Var, byte b) {
        this.a = b;
        this.b = es5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        es5 es5Var = this.b;
        switch (b) {
            case 0:
                w01 w01Var = es5Var.A;
                if (w01Var != null) {
                    es5Var.a.g(w01Var);
                    es5Var.A = null;
                    break;
                }
                break;
            default:
                es5Var.a(null, true, null);
                break;
        }
    }
}
