// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h28 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h28(j38 j38Var, boolean z, byte b) {
        this.a = b;
        this.b = j38Var;
        this.c = z;
    }

    @Override // tu3
    public final void a(axa axaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                t28 t28Var = j38Var.q1;
                if (axaVar == j38Var.w1) {
                    j38Var.w1 = null;
                    if (!z2) {
                        t28Var.setVisibility(8);
                        id8.e(j38Var.z1).g();
                        t28Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                d28 d28Var = j38Var.g1;
                if (axaVar == j38Var.p1) {
                    j38Var.p1 = null;
                    if (!z2) {
                        d28Var.setVisibility(8);
                    }
                    d28Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
