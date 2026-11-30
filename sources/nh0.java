// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph0 b;

    public /* synthetic */ nh0(ph0 ph0Var, byte b) {
        this.a = b;
        this.b = ph0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ph0 ph0Var = this.b;
        switch (b) {
            case 0:
                ph0Var.a(null, false);
                break;
            default:
                ph0Var.b(true);
                break;
        }
    }
}
