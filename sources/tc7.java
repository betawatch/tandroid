// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tc7(yt2 yt2Var, int i, byte b) {
        this.a = b;
        this.b = yt2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                yt2Var.accept(Integer.valueOf(i));
                break;
            default:
                yt2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
