// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lqa implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ uy4 c;

    public /* synthetic */ lqa(bta btaVar, uy4 uy4Var, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = uy4Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        uy4 uy4Var = this.c;
        bta btaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                btaVar.e2.setLoading(bool.booleanValue());
                if (uy4Var != null) {
                    uy4Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                btaVar.e2.setLoading(bool.booleanValue());
                if (uy4Var != null) {
                    uy4Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
