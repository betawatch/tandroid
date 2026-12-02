// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
