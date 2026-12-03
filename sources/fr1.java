// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fr1 extends k11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ md2 f;
    public final /* synthetic */ cw1 g;

    public /* synthetic */ fr1(cw1 cw1Var, int i, md2 md2Var, byte b) {
        this.d = b;
        this.g = cw1Var;
        this.e = i;
        this.f = md2Var;
    }

    @Override // k11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pl.f3(new he((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    pl.f3(new he((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    pl.f3(new he((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // k11
    public final void d() {
        byte b = this.d;
        md2 md2Var = this.f;
        int i = this.e;
        cw1 cw1Var = this.g;
        switch (b) {
            case 0:
                cw1Var.pc = i;
                cw1Var.qc = 6;
                md2Var.invalidate();
                break;
            case 1:
                cw1Var.pc = i;
                cw1Var.qc = 5;
                cw1Var.sc = null;
                md2Var.invalidate();
                break;
            default:
                cw1Var.pc = i;
                cw1Var.qc = 7;
                md2Var.invalidate();
                break;
        }
    }
}
