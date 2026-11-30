// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa4 b;

    public /* synthetic */ sa4(xa4 xa4Var, byte b) {
        this.a = b;
        this.b = xa4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        xa4 xa4Var = this.b;
        switch (b) {
            case 0:
                xa4Var.U = false;
                xa4Var.T = true;
                xa4Var.g();
                break;
            default:
                xa4Var.post(new sa4(xa4Var, b2));
                break;
        }
    }
}
