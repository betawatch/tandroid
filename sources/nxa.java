// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxa implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ qz4 c;

    public /* synthetic */ nxa(q0b q0bVar, qz4 qz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = qz4Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        qz4 qz4Var = this.c;
        q0b q0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (qz4Var != null) {
                    qz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (qz4Var != null) {
                    qz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
