// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fv1 extends l11 {
    public final /* synthetic */ bd2 d;
    public final /* synthetic */ jv1 e;

    public fv1(jv1 jv1Var, bd2 bd2Var) {
        this.e = jv1Var;
        this.d = bd2Var;
    }

    @Override // l11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        hm.d3(new zp1(this.e.a, (byte) 7), 250L);
    }

    @Override // l11
    public final void d() {
        zv1 zv1Var = this.e.a;
        bd2 bd2Var = this.d;
        zv1Var.oc = bd2Var.getMessageObject().e1();
        zv1Var.pc = 2;
        zv1Var.qc = null;
        bd2Var.invalidate();
    }
}
