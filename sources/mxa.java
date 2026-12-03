// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mxa implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ pz4 c;

    public /* synthetic */ mxa(p0b p0bVar, pz4 pz4Var, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = pz4Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        pz4 pz4Var = this.c;
        p0b p0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                p0bVar.b2.setLoading(bool.booleanValue());
                if (pz4Var != null) {
                    pz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                p0bVar.b2.setLoading(bool.booleanValue());
                if (pz4Var != null) {
                    pz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
