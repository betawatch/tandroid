// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fr1 extends r11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yd2 f;
    public final /* synthetic */ zv1 g;

    public /* synthetic */ fr1(zv1 zv1Var, int i, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.f = yd2Var;
    }

    @Override // r11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.h3(new be((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    bm.h3(new be((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    bm.h3(new be((Object) this, this.e, (byte) 20), 240L);
                    break;
                }
                break;
        }
    }

    @Override // r11
    public final void d() {
        byte b = this.d;
        yd2 yd2Var = this.f;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.Ac = i;
                zv1Var.Bc = 6;
                yd2Var.invalidate();
                break;
            case 1:
                zv1Var.Ac = i;
                zv1Var.Bc = 5;
                zv1Var.Dc = null;
                yd2Var.invalidate();
                break;
            default:
                zv1Var.Ac = i;
                zv1Var.Bc = 7;
                yd2Var.invalidate();
                break;
        }
    }
}
