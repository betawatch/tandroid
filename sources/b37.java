// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k37 b;

    public /* synthetic */ b37(k37 k37Var, byte b) {
        this.a = b;
        this.b = k37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k37 k37Var = this.b;
        switch (b) {
            case 0:
                k37Var.e();
                break;
            case 1:
                k37.k(k37Var.q, true, true);
                break;
            default:
                k37Var.e();
                break;
        }
    }
}
