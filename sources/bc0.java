// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
