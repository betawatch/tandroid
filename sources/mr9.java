// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pr9 b;

    public /* synthetic */ mr9(pr9 pr9Var, byte b) {
        this.a = b;
        this.b = pr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pr9 pr9Var = this.b;
        switch (b) {
            case 0:
                if (pr9Var.W != 0) {
                    pr9Var.V = true;
                    break;
                }
                break;
            default:
                pr9Var.c();
                break;
        }
    }
}
