// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rq1 extends x01 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yc2 f;
    public final /* synthetic */ ov1 g;

    public /* synthetic */ rq1(ov1 ov1Var, int i, yc2 yc2Var, byte b) {
        this.d = b;
        this.g = ov1Var;
        this.e = i;
        this.f = yc2Var;
    }

    @Override // x01
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // x01
    public final void d() {
        byte b = this.d;
        yc2 yc2Var = this.f;
        int i = this.e;
        ov1 ov1Var = this.g;
        switch (b) {
            case 0:
                ov1Var.pc = i;
                ov1Var.qc = 6;
                yc2Var.invalidate();
                break;
            case 1:
                ov1Var.pc = i;
                ov1Var.qc = 5;
                ov1Var.sc = null;
                yc2Var.invalidate();
                break;
            default:
                ov1Var.pc = i;
                ov1Var.qc = 7;
                yc2Var.invalidate();
                break;
        }
    }
}
