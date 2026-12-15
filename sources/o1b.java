// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1b implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ b25 c;

    public /* synthetic */ o1b(t4b t4bVar, b25 b25Var, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = b25Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        b25 b25Var = this.c;
        t4b t4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                t4bVar.b2.setLoading(bool.booleanValue());
                if (b25Var != null) {
                    b25Var.z0(bool.booleanValue());
                    break;
                }
                break;
            default:
                t4bVar.b2.setLoading(bool.booleanValue());
                if (b25Var != null) {
                    b25Var.z0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
