// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp6 b;

    public /* synthetic */ tl6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                cp6Var.b[cp6Var.a].e();
                cp6Var.H1(true, true);
                break;
            default:
                cp6Var.o0 = true;
                if (cp6Var.a != 0) {
                    cp6Var.T1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
