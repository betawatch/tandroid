// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a18 implements ru3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ a18(c28 c28Var, boolean z, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = z;
    }

    @Override // ru3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                m18 m18Var = c28Var.q1;
                if (nvaVar == c28Var.w1) {
                    c28Var.w1 = null;
                    if (!z2) {
                        m18Var.setVisibility(8);
                        ac8.e(c28Var.z1).g();
                        m18Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                w08 w08Var = c28Var.g1;
                if (nvaVar == c28Var.p1) {
                    c28Var.p1 = null;
                    if (!z2) {
                        w08Var.setVisibility(8);
                    }
                    w08Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
