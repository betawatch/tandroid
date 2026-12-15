// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n1b implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ a25 c;

    public /* synthetic */ n1b(s4b s4bVar, a25 a25Var, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = a25Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        a25 a25Var = this.c;
        s4b s4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                s4bVar.b2.setLoading(bool.booleanValue());
                if (a25Var != null) {
                    a25Var.z0(bool.booleanValue());
                    break;
                }
                break;
            default:
                s4bVar.b2.setLoading(bool.booleanValue());
                if (a25Var != null) {
                    a25Var.z0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
