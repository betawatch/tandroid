// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dc0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc0 b;

    public /* synthetic */ dc0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    oc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    oc0Var.i0();
                }
                if (i == 1) {
                    oc0Var.k0();
                    break;
                }
                break;
        }
    }
}
