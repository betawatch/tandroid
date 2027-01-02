// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rs6 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ uzc c;

    public /* synthetic */ rs6(ut6 ut6Var, uzc uzcVar, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = uzcVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        uzc uzcVar = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.j1(uzcVar.id, false);
                break;
            default:
                ut6Var.i1(uzcVar.id, false);
                break;
        }
    }
}
