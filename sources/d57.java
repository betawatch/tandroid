// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class d57 implements sv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq b;
    public final /* synthetic */ dg6 c;
    public final /* synthetic */ qy6 d;

    public /* synthetic */ d57(jq jqVar, dg6 dg6Var, qy6 qy6Var, byte b) {
        this.a = b;
        this.b = jqVar;
        this.c = dg6Var;
        this.d = qy6Var;
    }

    @Override // sv2
    public final void accept(Object obj) {
        byte b = this.a;
        qy6 qy6Var = this.d;
        dg6 dg6Var = this.c;
        jq jqVar = this.b;
        f57 f57Var = (f57) obj;
        switch (b) {
            case 0:
                f57Var.u(jqVar.b, (b57) jqVar.c, dg6Var, qy6Var);
                break;
            default:
                f57Var.s(jqVar.b, (b57) jqVar.c, dg6Var, qy6Var);
                break;
        }
    }
}
