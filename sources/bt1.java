// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bt1 extends j31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dg2 f;
    public final /* synthetic */ wx1 g;

    public /* synthetic */ bt1(wx1 wx1Var, int i, dg2 dg2Var, byte b) {
        this.d = b;
        this.g = wx1Var;
        this.e = i;
        this.f = dg2Var;
    }

    @Override // j31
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

    @Override // j31
    public final void d() {
        byte b = this.d;
        dg2 dg2Var = this.f;
        int i = this.e;
        wx1 wx1Var = this.g;
        switch (b) {
            case 0:
                wx1Var.Fc = i;
                wx1Var.Gc = 6;
                dg2Var.invalidate();
                break;
            case 1:
                wx1Var.Fc = i;
                wx1Var.Gc = 5;
                wx1Var.Ic = null;
                dg2Var.invalidate();
                break;
            default:
                wx1Var.Fc = i;
                wx1Var.Gc = 7;
                dg2Var.invalidate();
                break;
        }
    }
}
