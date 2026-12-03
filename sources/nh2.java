// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh2 implements ln6, rsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh2 b;

    public /* synthetic */ nh2(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override // ln6
    public final boolean a(mn6 mn6Var, boolean z) {
        sh2 sh2Var = this.b.d;
        return sh2Var.i0(sh2Var.a.E(((Integer) mn6Var.getTag()).intValue()), !z, mn6Var);
    }

    @Override // rsa
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        oh2 oh2Var = this.b;
        switch (b) {
            case 1:
                sh2 sh2Var = oh2Var.d;
                if (sh2Var.r != null) {
                    int i2 = sh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    sh2Var.p1 = i;
                    if (z) {
                        mh2 A0 = sh2Var.A0();
                        sh2Var.F0();
                        sh2Var.D0(A0);
                    }
                    sh2Var.a.g(sh2Var.P0);
                    break;
                }
                break;
            default:
                oh2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // rsa
    public final void p() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
