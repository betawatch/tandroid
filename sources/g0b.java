// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g0b implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ j15 c;

    public /* synthetic */ g0b(h3b h3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = j15Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        j15 j15Var = this.c;
        h3b h3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                h3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                h3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
