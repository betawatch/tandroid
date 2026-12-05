// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class er1 extends k11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ld2 f;
    public final /* synthetic */ bw1 g;

    public /* synthetic */ er1(bw1 bw1Var, int i, ld2 ld2Var, byte b) {
        this.d = b;
        this.g = bw1Var;
        this.e = i;
        this.f = ld2Var;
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
        ld2 ld2Var = this.f;
        int i = this.e;
        bw1 bw1Var = this.g;
        switch (b) {
            case 0:
                bw1Var.uc = i;
                bw1Var.vc = 6;
                ld2Var.invalidate();
                break;
            case 1:
                bw1Var.uc = i;
                bw1Var.vc = 5;
                bw1Var.xc = null;
                ld2Var.invalidate();
                break;
            default:
                bw1Var.uc = i;
                bw1Var.vc = 7;
                ld2Var.invalidate();
                break;
        }
    }
}
