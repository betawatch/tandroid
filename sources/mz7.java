// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h08 b;
    public final /* synthetic */ gt9 c;

    public /* synthetic */ mz7(h08 h08Var, gt9 gt9Var, byte b) {
        this.a = b;
        this.b = h08Var;
        this.c = gt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gt9 gt9Var = this.c;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.C0(gt9Var, true);
                break;
            default:
                h08Var.B0(gt9Var);
                break;
        }
    }
}
