// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj7 b;

    public /* synthetic */ rj7(sj7 sj7Var, byte b) {
        this.a = b;
        this.b = sj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sj7 sj7Var = this.b;
        switch (b) {
            case 0:
                sj7Var.x();
                break;
            default:
                sj7Var.m(true);
                break;
        }
    }
}
