// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c58 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g68 b;

    public /* synthetic */ c58(g68 g68Var, byte b) {
        this.a = b;
        this.b = g68Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        g68 g68Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                kr1 kr1Var = g68Var.J;
                if (kr1Var != null) {
                    kr1Var.F(num.intValue());
                    break;
                }
                break;
            default:
                g68Var.r = false;
                g68Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    g68Var.z0();
                    g68Var.finishFragment();
                    g68Var.H0();
                    break;
                }
                break;
        }
    }
}
