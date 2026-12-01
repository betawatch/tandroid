// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nb0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb0 b;

    public /* synthetic */ nb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    yb0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    yb0Var.i0();
                }
                if (i == 1) {
                    yb0Var.k0();
                    break;
                }
                break;
        }
    }
}
