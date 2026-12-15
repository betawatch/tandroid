// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lr1 extends u11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yd2 f;
    public final /* synthetic */ gw1 g;

    public /* synthetic */ lr1(gw1 gw1Var, int i, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = gw1Var;
        this.e = i;
        this.f = yd2Var;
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
        yd2 yd2Var = this.f;
        int i = this.e;
        gw1 gw1Var = this.g;
        switch (b) {
            case 0:
                gw1Var.xc = i;
                gw1Var.yc = 6;
                yd2Var.invalidate();
                break;
            case 1:
                gw1Var.xc = i;
                gw1Var.yc = 5;
                gw1Var.Ac = null;
                yd2Var.invalidate();
                break;
            default:
                gw1Var.xc = i;
                gw1Var.yc = 7;
                yd2Var.invalidate();
                break;
        }
    }
}
