// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n78 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q88 b;

    public /* synthetic */ n78(q88 q88Var, byte b) {
        this.a = b;
        this.b = q88Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        q88 q88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vr1 vr1Var = q88Var.J;
                if (vr1Var != null) {
                    vr1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                q88Var.r = false;
                q88Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    q88Var.z0();
                    q88Var.finishFragment();
                    q88Var.H0();
                    break;
                }
                break;
        }
    }
}
