// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class p57 implements uv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq b;
    public final /* synthetic */ eg6 c;
    public final /* synthetic */ cz6 d;

    public /* synthetic */ p57(jq jqVar, eg6 eg6Var, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = jqVar;
        this.c = eg6Var;
        this.d = cz6Var;
    }

    @Override // uv2
    public final void accept(Object obj) {
        byte b = this.a;
        cz6 cz6Var = this.d;
        eg6 eg6Var = this.c;
        jq jqVar = this.b;
        r57 r57Var = (r57) obj;
        switch (b) {
            case 0:
                r57Var.u(jqVar.b, (n57) jqVar.c, eg6Var, cz6Var);
                break;
            default:
                r57Var.s(jqVar.b, (n57) jqVar.c, eg6Var, cz6Var);
                break;
        }
    }
}
