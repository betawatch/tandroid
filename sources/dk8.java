// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk8 b;

    public /* synthetic */ dk8(lk8 lk8Var, boolean z) {
        this.a = (byte) 0;
        this.b = lk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lk8 lk8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new dk8(lk8Var, (byte) 3));
                ec2 ec2Var = lk8Var.M;
                if (ec2Var != null) {
                    ec2Var.setVisibility(0);
                    ec2 ec2Var2 = lk8Var.M;
                    ec2Var2.d6 = null;
                    ec2Var2.invalidate();
                }
                vt1 vt1Var = lk8Var.f0;
                if (vt1Var != null) {
                    gl.d3(vt1Var);
                    lk8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                lk8Var.b(false);
                break;
            case 2:
                lk8Var.b(false);
                break;
            default:
                lk8Var.c();
                break;
        }
    }

    public /* synthetic */ dk8(lk8 lk8Var, byte b) {
        this.a = b;
        this.b = lk8Var;
    }
}
