// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d88 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g98 b;

    public /* synthetic */ d88(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                is1 is1Var = g98Var.J;
                if (is1Var != null) {
                    is1Var.D(num.intValue());
                    break;
                }
                break;
            default:
                g98Var.r = false;
                g98Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    g98Var.A0();
                    g98Var.finishFragment();
                    g98Var.I0();
                    break;
                }
                break;
        }
    }
}
