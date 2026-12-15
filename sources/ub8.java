// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub8 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc8 b;

    public /* synthetic */ ub8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = xc8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                xc8Var.r = false;
                xc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    xc8Var.B0();
                    xc8Var.finishFragment();
                    xc8Var.J0();
                    break;
                }
                break;
        }
    }
}
