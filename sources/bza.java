// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bza implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ zz4 c;

    public /* synthetic */ bza(d2b d2bVar, zz4 zz4Var, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = zz4Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        zz4 zz4Var = this.c;
        d2b d2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                d2bVar.b2.setLoading(bool.booleanValue());
                if (zz4Var != null) {
                    zz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                d2bVar.b2.setLoading(bool.booleanValue());
                if (zz4Var != null) {
                    zz4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
