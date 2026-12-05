// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
