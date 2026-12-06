// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class l47 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq b;
    public final /* synthetic */ ze6 c;
    public final /* synthetic */ xx6 d;

    public /* synthetic */ l47(cq cqVar, ze6 ze6Var, xx6 xx6Var, byte b) {
        this.a = b;
        this.b = cqVar;
        this.c = ze6Var;
        this.d = xx6Var;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        xx6 xx6Var = this.d;
        ze6 ze6Var = this.c;
        cq cqVar = this.b;
        n47 n47Var = (n47) obj;
        switch (b) {
            case 0:
                n47Var.u(cqVar.b, (j47) cqVar.c, ze6Var, xx6Var);
                break;
            default:
                n47Var.s(cqVar.b, (j47) cqVar.c, ze6Var, xx6Var);
                break;
        }
    }
}
