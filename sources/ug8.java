// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg8 b;

    public /* synthetic */ ug8(yg8 yg8Var, byte b) {
        this.a = b;
        this.b = yg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yg8 yg8Var = this.b;
        switch (b) {
            case 0:
                yg8Var.d();
                break;
            default:
                yg8Var.f();
                break;
        }
    }
}
