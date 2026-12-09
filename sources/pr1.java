// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pr1 extends u11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ vd2 f;
    public final /* synthetic */ kw1 g;

    public /* synthetic */ pr1(kw1 kw1Var, int i, vd2 vd2Var, byte b) {
        this.d = b;
        this.g = kw1Var;
        this.e = i;
        this.f = vd2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.g3(new be((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    bm.g3(new be((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    bm.g3(new be((Object) this, this.e, (byte) 20), 240L);
                    break;
                }
                break;
        }
    }

    @Override // u11
    public final void d() {
        byte b = this.d;
        vd2 vd2Var = this.f;
        int i = this.e;
        kw1 kw1Var = this.g;
        switch (b) {
            case 0:
                kw1Var.uc = i;
                kw1Var.vc = 6;
                vd2Var.invalidate();
                break;
            case 1:
                kw1Var.uc = i;
                kw1Var.vc = 5;
                kw1Var.xc = null;
                vd2Var.invalidate();
                break;
            default:
                kw1Var.uc = i;
                kw1Var.vc = 7;
                vd2Var.invalidate();
                break;
        }
    }
}
