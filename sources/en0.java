// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn0 b;

    public /* synthetic */ en0(tn0 tn0Var, byte b) {
        this.a = b;
        this.b = tn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tn0 tn0Var = this.b;
        switch (b) {
            case 0:
                tn0Var.a(null);
                break;
            default:
                hl.d3(new en0(tn0Var, (byte) 0));
                break;
        }
    }
}
