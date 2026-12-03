// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ac0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc0 b;

    public /* synthetic */ ac0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    lc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    lc0Var.i0();
                }
                if (i == 1) {
                    lc0Var.k0();
                    break;
                }
                break;
        }
    }
}
