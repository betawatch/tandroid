// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class jab implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ j75 c;

    public /* synthetic */ jab(ndb ndbVar, j75 j75Var, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = j75Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        j75 j75Var = this.c;
        ndb ndbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                ndbVar.e2.setLoading(bool.booleanValue());
                if (j75Var != null) {
                    j75Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                ndbVar.e2.setLoading(bool.booleanValue());
                if (j75Var != null) {
                    j75Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
