// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class twa implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ wy4 c;

    public /* synthetic */ twa(wza wzaVar, wy4 wy4Var, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = wy4Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        wy4 wy4Var = this.c;
        wza wzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                wzaVar.b2.setLoading(bool.booleanValue());
                if (wy4Var != null) {
                    wy4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                wzaVar.b2.setLoading(bool.booleanValue());
                if (wy4Var != null) {
                    wy4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
