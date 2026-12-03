// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class u37 implements kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp b;
    public final /* synthetic */ je6 c;
    public final /* synthetic */ gx6 d;

    public /* synthetic */ u37(wp wpVar, je6 je6Var, gx6 gx6Var, byte b) {
        this.a = b;
        this.b = wpVar;
        this.c = je6Var;
        this.d = gx6Var;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        gx6 gx6Var = this.d;
        je6 je6Var = this.c;
        wp wpVar = this.b;
        w37 w37Var = (w37) obj;
        switch (b) {
            case 0:
                w37Var.u(wpVar.b, (s37) wpVar.c, je6Var, gx6Var);
                break;
            default:
                w37Var.s(wpVar.b, (s37) wpVar.c, je6Var, gx6Var);
                break;
        }
    }
}
