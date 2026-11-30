// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv4 b;

    public /* synthetic */ hv4(kv4 kv4Var, byte b) {
        this.a = b;
        this.b = kv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kv4 kv4Var = this.b;
        switch (b) {
            case 0:
                kv4Var.dismiss();
                break;
            default:
                kv4Var.F0();
                break;
        }
    }
}
