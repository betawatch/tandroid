// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uu1 extends x01 {
    public final /* synthetic */ yc2 d;
    public final /* synthetic */ yu1 e;

    public uu1(yu1 yu1Var, yc2 yc2Var) {
        this.e = yu1Var;
        this.d = yc2Var;
    }

    @Override // x01
    public final void c(boolean z) {
        if (z) {
            return;
        }
        gl.e3(new np1(this.e.a, (byte) 7), 250L);
    }

    @Override // x01
    public final void d() {
        ov1 ov1Var = this.e.a;
        yc2 yc2Var = this.d;
        ov1Var.pc = yc2Var.getMessageObject().e1();
        ov1Var.qc = 2;
        ov1Var.rc = null;
        yc2Var.invalidate();
    }
}
