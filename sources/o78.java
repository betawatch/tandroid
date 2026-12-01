// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o78 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r88 b;

    public /* synthetic */ o78(r88 r88Var, byte b) {
        this.a = b;
        this.b = r88Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        r88 r88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vr1 vr1Var = r88Var.J;
                if (vr1Var != null) {
                    vr1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                r88Var.r = false;
                r88Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    r88Var.A0();
                    r88Var.finishFragment();
                    r88Var.I0();
                    break;
                }
                break;
        }
    }
}
