// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aab implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ f75 c;

    public /* synthetic */ aab(hdb hdbVar, f75 f75Var, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = f75Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        f75 f75Var = this.c;
        hdb hdbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                hdbVar.e2.setLoading(bool.booleanValue());
                if (f75Var != null) {
                    f75Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                hdbVar.e2.setLoading(bool.booleanValue());
                if (f75Var != null) {
                    f75Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
