// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz8 b;

    public /* synthetic */ lz8(rz8 rz8Var, byte b) {
        this.a = b;
        this.b = rz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz8 rz8Var = this.b;
        switch (b) {
            case 0:
                rz8Var.e0 = true;
                break;
            case 1:
                rz8Var.u();
                break;
            default:
                if (!rz8Var.k0) {
                    dw6 dw6Var = rz8Var.J;
                    dw6Var.getClass();
                    dw6Var.h(rz8Var);
                    break;
                }
                break;
        }
    }
}
