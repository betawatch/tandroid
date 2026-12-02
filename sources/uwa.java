// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
