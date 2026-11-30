// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd5 b;

    public /* synthetic */ ad5(bd5 bd5Var, byte b) {
        this.a = b;
        this.b = bd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bd5 bd5Var = this.b;
        switch (b) {
            case 0:
                int width = bd5Var.getWidth();
                int height = bd5Var.getHeight();
                if (bd5Var.w && !bd5Var.y && width > 0 && height > 0 && !bd5Var.a.isEmpty() && bd5Var.F > 0.0f && bd5Var.b() && Math.abs(Math.log((width / height) / bd5Var.F)) > 0.06d) {
                    bd5Var.f(true);
                    break;
                }
                break;
            default:
                if (bd5Var.y) {
                    bd5Var.g();
                    bd5Var.post(new ad5(bd5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
