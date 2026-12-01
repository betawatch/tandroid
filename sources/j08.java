// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j08 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l18 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j08(l18 l18Var, boolean z, byte b) {
        this.a = b;
        this.b = l18Var;
        this.c = z;
    }

    @Override // yt3
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                v08 v08Var = l18Var.m1;
                if (tuaVar == l18Var.s1) {
                    l18Var.s1 = null;
                    if (!z2) {
                        v08Var.setVisibility(8);
                        jb8.e(l18Var.v1).g();
                        v08Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                f08 f08Var = l18Var.c1;
                if (tuaVar == l18Var.l1) {
                    l18Var.l1 = null;
                    if (!z2) {
                        f08Var.setVisibility(8);
                    }
                    f08Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
