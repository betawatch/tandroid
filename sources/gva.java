// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gva implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ q05 c;

    public /* synthetic */ gva(zxa zxaVar, q05 q05Var, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = q05Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        q05 q05Var = this.c;
        zxa zxaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zxaVar.e2.setLoading(bool.booleanValue());
                if (q05Var != null) {
                    q05Var.z0(bool.booleanValue());
                    break;
                }
                break;
            default:
                zxaVar.e2.setLoading(bool.booleanValue());
                if (q05Var != null) {
                    q05Var.z0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
