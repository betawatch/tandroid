// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uwa implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ vy4 c;

    public /* synthetic */ uwa(xza xzaVar, vy4 vy4Var, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = vy4Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        vy4 vy4Var = this.c;
        xza xzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                xzaVar.b2.setLoading(bool.booleanValue());
                if (vy4Var != null) {
                    vy4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                xzaVar.b2.setLoading(bool.booleanValue());
                if (vy4Var != null) {
                    vy4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
