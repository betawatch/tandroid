// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l3b implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ k25 c;

    public /* synthetic */ l3b(o6b o6bVar, k25 k25Var, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = k25Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        k25 k25Var = this.c;
        o6b o6bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                o6bVar.b2.setLoading(bool.booleanValue());
                if (k25Var != null) {
                    k25Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                o6bVar.b2.setLoading(bool.booleanValue());
                if (k25Var != null) {
                    k25Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
