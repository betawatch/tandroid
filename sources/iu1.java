// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class iu1 extends m01 {
    public final /* synthetic */ ec2 d;
    public final /* synthetic */ mu1 e;

    public iu1(mu1 mu1Var, ec2 ec2Var) {
        this.e = mu1Var;
        this.d = ec2Var;
    }

    @Override // m01
    public final void c(boolean z) {
        if (z) {
            return;
        }
        gl.e3(new bp1(this.e.a, (byte) 7), 250L);
    }

    @Override // m01
    public final void d() {
        cv1 cv1Var = this.e.a;
        ec2 ec2Var = this.d;
        cv1Var.mc = ec2Var.getMessageObject().e1();
        cv1Var.nc = 2;
        cv1Var.oc = null;
        ec2Var.invalidate();
    }
}
