// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u1b implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ g35 c;

    public /* synthetic */ u1b(v4b v4bVar, g35 g35Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = g35Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        g35 g35Var = this.c;
        v4b v4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                v4bVar.e2.setLoading(bool.booleanValue());
                if (g35Var != null) {
                    g35Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                v4bVar.e2.setLoading(bool.booleanValue());
                if (g35Var != null) {
                    g35Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
