// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic4 b;

    public /* synthetic */ dc4(ic4 ic4Var, byte b) {
        this.a = b;
        this.b = ic4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ic4 ic4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ic4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = ic4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
