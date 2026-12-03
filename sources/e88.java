// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e88 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h98 b;

    public /* synthetic */ e88(h98 h98Var, byte b) {
        this.a = b;
        this.b = h98Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        h98 h98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                js1 js1Var = h98Var.J;
                if (js1Var != null) {
                    js1Var.D(num.intValue());
                    break;
                }
                break;
            default:
                h98Var.r = false;
                h98Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    h98Var.A0();
                    h98Var.finishFragment();
                    h98Var.I0();
                    break;
                }
                break;
        }
    }
}
