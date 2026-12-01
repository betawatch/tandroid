// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g05 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e05(g05 g05Var, boolean z, byte b) {
        this.a = b;
        this.b = g05Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    g05Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    g05Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
