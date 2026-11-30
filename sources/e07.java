// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v07 b;

    public /* synthetic */ e07(v07 v07Var, byte b) {
        this.a = b;
        this.b = v07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                v07Var.m0(new e07(v07Var, (byte) 1));
                break;
            default:
                v07Var.p0();
                break;
        }
    }
}
