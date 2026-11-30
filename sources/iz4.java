// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ iz4(kz4 kz4Var, boolean z, byte b) {
        this.a = b;
        this.b = kz4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kz4Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    kz4Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
