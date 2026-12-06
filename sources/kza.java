// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kza implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ f05 c;

    public /* synthetic */ kza(m2b m2bVar, f05 f05Var, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = f05Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        f05 f05Var = this.c;
        m2b m2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                m2bVar.b2.setLoading(bool.booleanValue());
                if (f05Var != null) {
                    f05Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                m2bVar.b2.setLoading(bool.booleanValue());
                if (f05Var != null) {
                    f05Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
