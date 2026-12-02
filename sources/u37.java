// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
