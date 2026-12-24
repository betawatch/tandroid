// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dt1 extends l31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ eg2 f;
    public final /* synthetic */ yx1 g;

    public /* synthetic */ dt1(yx1 yx1Var, int i, eg2 eg2Var, byte b) {
        this.d = b;
        this.g = yx1Var;
        this.e = i;
        this.f = eg2Var;
    }

    @Override // l31
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cn.h3(new cf((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    cn.h3(new cf((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    cn.h3(new cf((Object) this, this.e, (byte) 20), 240L);
                    break;
                }
                break;
        }
    }

    @Override // l31
    public final void d() {
        byte b = this.d;
        eg2 eg2Var = this.f;
        int i = this.e;
        yx1 yx1Var = this.g;
        switch (b) {
            case 0:
                yx1Var.Fc = i;
                yx1Var.Gc = 6;
                eg2Var.invalidate();
                break;
            case 1:
                yx1Var.Fc = i;
                yx1Var.Gc = 5;
                yx1Var.Ic = null;
                eg2Var.invalidate();
                break;
            default:
                yx1Var.Fc = i;
                yx1Var.Gc = 7;
                eg2Var.invalidate();
                break;
        }
    }
}
