// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxa implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ rz4 c;

    public /* synthetic */ nxa(q0b q0bVar, rz4 rz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = rz4Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        rz4 rz4Var = this.c;
        q0b q0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (rz4Var != null) {
                    rz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (rz4Var != null) {
                    rz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
