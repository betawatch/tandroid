// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class m37 implements zt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq b;
    public final /* synthetic */ ud6 c;
    public final /* synthetic */ ax6 d;

    public /* synthetic */ m37(yq yqVar, ud6 ud6Var, ax6 ax6Var, byte b) {
        this.a = b;
        this.b = yqVar;
        this.c = ud6Var;
        this.d = ax6Var;
    }

    @Override // zt2
    public final void accept(Object obj) {
        byte b = this.a;
        ax6 ax6Var = this.d;
        ud6 ud6Var = this.c;
        yq yqVar = this.b;
        o37 o37Var = (o37) obj;
        switch (b) {
            case 0:
                o37Var.u(yqVar.b, (k37) yqVar.c, ud6Var, ax6Var);
                break;
            default:
                o37Var.s(yqVar.b, (k37) yqVar.c, ud6Var, ax6Var);
                break;
        }
    }
}
