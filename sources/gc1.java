// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gc1(hc1 hc1Var, boolean z, byte b) {
        this.a = b;
        this.b = hc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        hc1 hc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hc1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    hc1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
