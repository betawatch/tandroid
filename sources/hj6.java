// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk3 b;

    public /* synthetic */ hj6(lk3 lk3Var, byte b) {
        this.a = b;
        this.b = lk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lk3 lk3Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new hj6(lk3Var, (byte) 1));
                break;
            default:
                lk3Var.a("CANCELLED");
                break;
        }
    }
}
