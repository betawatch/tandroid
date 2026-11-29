// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qua implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ ay4 c;

    public /* synthetic */ qua(sxa sxaVar, ay4 ay4Var, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = ay4Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        ay4 ay4Var = this.c;
        sxa sxaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                sxaVar.f2.setLoading(bool.booleanValue());
                if (ay4Var != null) {
                    ay4Var.G0(bool.booleanValue());
                    break;
                }
                break;
            default:
                sxaVar.f2.setLoading(bool.booleanValue());
                if (ay4Var != null) {
                    ay4Var.G0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
