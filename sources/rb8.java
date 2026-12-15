// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb8 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc8 b;

    public /* synthetic */ rb8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = uc8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                uc8Var.r = false;
                uc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    uc8Var.B0();
                    uc8Var.finishFragment();
                    uc8Var.J0();
                    break;
                }
                break;
        }
    }
}
