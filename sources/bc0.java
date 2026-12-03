// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bc0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc0 b;

    public /* synthetic */ bc0(mc0 mc0Var, byte b) {
        this.a = b;
        this.b = mc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        mc0 mc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    mc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    mc0Var.i0();
                }
                if (i == 1) {
                    mc0Var.k0();
                    break;
                }
                break;
        }
    }
}
