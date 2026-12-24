// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ibb implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ m75 c;

    public /* synthetic */ ibb(meb mebVar, m75 m75Var, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = m75Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        m75 m75Var = this.c;
        meb mebVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                mebVar.e2.setLoading(bool.booleanValue());
                if (m75Var != null) {
                    m75Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                mebVar.e2.setLoading(bool.booleanValue());
                if (m75Var != null) {
                    m75Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
