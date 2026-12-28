// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class c67 implements nv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq b;
    public final /* synthetic */ eh6 c;
    public final /* synthetic */ rz6 d;

    public /* synthetic */ c67(wq wqVar, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = wqVar;
        this.c = eh6Var;
        this.d = rz6Var;
    }

    @Override // nv2
    public final void accept(Object obj) {
        byte b = this.a;
        rz6 rz6Var = this.d;
        eh6 eh6Var = this.c;
        wq wqVar = this.b;
        e67 e67Var = (e67) obj;
        switch (b) {
            case 0:
                e67Var.u(wqVar.b, (a67) wqVar.c, eh6Var, rz6Var);
                break;
            default:
                e67Var.s(wqVar.b, (a67) wqVar.c, eh6Var, rz6Var);
                break;
        }
    }
}
