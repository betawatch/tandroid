// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md8 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe8 b;

    public /* synthetic */ md8(oe8 oe8Var, byte b) {
        this.a = b;
        this.b = oe8Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        oe8 oe8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ks1 ks1Var = oe8Var.J;
                if (ks1Var != null) {
                    ks1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                oe8Var.r = false;
                oe8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    oe8Var.B0();
                    oe8Var.finishFragment();
                    oe8Var.J0();
                    break;
                }
                break;
        }
    }
}
