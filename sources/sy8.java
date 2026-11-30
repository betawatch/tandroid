// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sy8(vy8 vy8Var, int i, byte b) {
        this.a = b;
        this.b = vy8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vy8 vy8Var = this.b;
        switch (b) {
            case 0:
                vy8Var.b.e(i, vy8Var.d.i(i));
                break;
            default:
                vy8Var.b.e(i, vy8Var.d.i(i));
                break;
        }
    }
}
