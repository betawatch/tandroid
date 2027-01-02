// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class e17 implements ct2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq b;
    public final /* synthetic */ sb6 c;
    public final /* synthetic */ tu6 d;

    public /* synthetic */ e17(yq yqVar, sb6 sb6Var, tu6 tu6Var, byte b) {
        this.a = b;
        this.b = yqVar;
        this.c = sb6Var;
        this.d = tu6Var;
    }

    @Override // ct2
    public final void accept(Object obj) {
        byte b = this.a;
        tu6 tu6Var = this.d;
        sb6 sb6Var = this.c;
        yq yqVar = this.b;
        g17 g17Var = (g17) obj;
        switch (b) {
            case 0:
                g17Var.u(yqVar.b, (c17) yqVar.c, sb6Var, tu6Var);
                break;
            default:
                g17Var.f(yqVar.b, (c17) yqVar.c, sb6Var, tu6Var);
                break;
        }
    }
}
