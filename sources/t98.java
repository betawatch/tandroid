// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t98 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa8 b;

    public /* synthetic */ t98(wa8 wa8Var, byte b) {
        this.a = b;
        this.b = wa8Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        wa8 wa8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                os1 os1Var = wa8Var.J;
                if (os1Var != null) {
                    os1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                wa8Var.r = false;
                wa8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    wa8Var.A0();
                    wa8Var.finishFragment();
                    wa8Var.I0();
                    break;
                }
                break;
        }
    }
}
