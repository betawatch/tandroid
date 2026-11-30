// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px8 b;

    public /* synthetic */ fx8(px8 px8Var, byte b) {
        this.a = b;
        this.b = px8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px8 px8Var = this.b;
        switch (b) {
            case 0:
                px8Var.b();
                break;
            case 1:
                px8Var.c();
                break;
            case 2:
                px8Var.f(false);
                break;
            default:
                px8Var.d();
                break;
        }
    }
}
