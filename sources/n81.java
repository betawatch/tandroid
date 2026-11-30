// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k91 b;

    public /* synthetic */ n81(k91 k91Var, byte b) {
        this.a = b;
        this.b = k91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k91 k91Var = this.b;
        switch (b) {
            case 0:
                k91Var.k0(false);
                break;
            default:
                k91Var.b0();
                break;
        }
    }
}
