// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh9 b;

    public /* synthetic */ ah9(dh9 dh9Var, byte b) {
        this.a = b;
        this.b = dh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dh9 dh9Var = this.b;
        switch (b) {
            case 0:
                dh9Var.Z0();
                break;
            default:
                dh9Var.d2.O(true);
                hl.e3(new ah9(dh9Var, (byte) 0), 150L);
                break;
        }
    }
}
