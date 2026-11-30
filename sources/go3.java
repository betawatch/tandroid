// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po3 b;

    public /* synthetic */ go3(po3 po3Var, byte b) {
        this.a = b;
        this.b = po3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po3 po3Var = this.b;
        switch (b) {
            case 0:
                po3Var.d(null);
                break;
            case 1:
                po3Var.g = true;
                po3Var.d(null);
                break;
            case 2:
                po3Var.d(null);
                break;
            default:
                po3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
