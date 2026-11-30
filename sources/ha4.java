// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra4 b;

    public /* synthetic */ ha4(ra4 ra4Var, byte b) {
        this.a = b;
        this.b = ra4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ra4 ra4Var = this.b;
        switch (b) {
            case 0:
                ra4Var.s();
                break;
            default:
                ra4Var.requestLayout();
                break;
        }
    }
}
