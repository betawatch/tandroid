// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1b implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ d25 c;

    public /* synthetic */ q1b(v4b v4bVar, d25 d25Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = d25Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        d25 d25Var = this.c;
        v4b v4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                v4bVar.b2.setLoading(bool.booleanValue());
                if (d25Var != null) {
                    d25Var.z0(bool.booleanValue());
                    break;
                }
                break;
            default:
                v4bVar.b2.setLoading(bool.booleanValue());
                if (d25Var != null) {
                    d25Var.z0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
