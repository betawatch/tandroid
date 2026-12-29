// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd8 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne8 b;

    public /* synthetic */ kd8(ne8 ne8Var, byte b) {
        this.a = b;
        this.b = ne8Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ne8 ne8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                os1 os1Var = ne8Var.M;
                if (os1Var != null) {
                    os1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                ne8Var.r = false;
                ne8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    ne8Var.I0();
                    ne8Var.finishFragment();
                    ne8Var.Q0();
                    break;
                }
                break;
        }
    }
}
