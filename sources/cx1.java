// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cx1 extends j31 {
    public final /* synthetic */ dg2 d;
    public final /* synthetic */ gx1 e;

    public cx1(gx1 gx1Var, dg2 dg2Var) {
        this.e = gx1Var;
        this.d = dg2Var;
    }

    @Override // j31
    public final void c(boolean z) {
        if (z) {
            return;
        }
        cn.h3(new zr1(this.e.a, (byte) 9), 250L);
    }

    @Override // j31
    public final void d() {
        wx1 wx1Var = this.e.a;
        dg2 dg2Var = this.d;
        wx1Var.Fc = dg2Var.getMessageObject().i1();
        wx1Var.Gc = 2;
        wx1Var.Hc = null;
        dg2Var.invalidate();
    }
}
