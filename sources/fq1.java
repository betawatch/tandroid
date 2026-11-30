// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fq1 extends m01 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ec2 f;
    public final /* synthetic */ cv1 g;

    public /* synthetic */ fq1(cv1 cv1Var, int i, ec2 ec2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.f = ec2Var;
    }

    @Override // m01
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

    @Override // m01
    public final void d() {
        byte b = this.d;
        ec2 ec2Var = this.f;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.mc = i;
                cv1Var.nc = 6;
                ec2Var.invalidate();
                break;
            case 1:
                cv1Var.mc = i;
                cv1Var.nc = 5;
                cv1Var.pc = null;
                ec2Var.invalidate();
                break;
            default:
                cv1Var.mc = i;
                cv1Var.nc = 7;
                ec2Var.invalidate();
                break;
        }
    }
}
