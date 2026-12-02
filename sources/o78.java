// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
