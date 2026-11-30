// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fq1 extends m01 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ fc2 f;
    public final /* synthetic */ cv1 g;

    public /* synthetic */ fq1(cv1 cv1Var, int i, fc2 fc2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.f = fc2Var;
    }

    @Override // m01
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hl.e3(new zd((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    hl.e3(new zd((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    hl.e3(new zd((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // m01
    public final void d() {
        byte b = this.d;
        fc2 fc2Var = this.f;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.pc = i;
                cv1Var.qc = 6;
                fc2Var.invalidate();
                break;
            case 1:
                cv1Var.pc = i;
                cv1Var.qc = 5;
                cv1Var.sc = null;
                fc2Var.invalidate();
                break;
            default:
                cv1Var.pc = i;
                cv1Var.qc = 7;
                fc2Var.invalidate();
                break;
        }
    }
}
