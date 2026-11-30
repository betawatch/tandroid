// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hua implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ ex4 c;

    public /* synthetic */ hua(kxa kxaVar, ex4 ex4Var, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = ex4Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        ex4 ex4Var = this.c;
        kxa kxaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                kxaVar.f2.setLoading(bool.booleanValue());
                if (ex4Var != null) {
                    ex4Var.G0(bool.booleanValue());
                    break;
                }
                break;
            default:
                kxaVar.f2.setLoading(bool.booleanValue());
                if (ex4Var != null) {
                    ex4Var.G0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
