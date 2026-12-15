// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k1b implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ y15 c;

    public /* synthetic */ k1b(p4b p4bVar, y15 y15Var, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = y15Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        y15 y15Var = this.c;
        p4b p4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                p4bVar.b2.setLoading(bool.booleanValue());
                if (y15Var != null) {
                    y15Var.z0(bool.booleanValue());
                    break;
                }
                break;
            default:
                p4bVar.b2.setLoading(bool.booleanValue());
                if (y15Var != null) {
                    y15Var.z0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
