// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class e67 implements ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq b;
    public final /* synthetic */ eh6 c;
    public final /* synthetic */ rz6 d;

    public /* synthetic */ e67(kq kqVar, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = eh6Var;
        this.d = rz6Var;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        rz6 rz6Var = this.d;
        eh6 eh6Var = this.c;
        kq kqVar = this.b;
        g67 g67Var = (g67) obj;
        switch (b) {
            case 0:
                g67Var.u(kqVar.b, (c67) kqVar.c, eh6Var, rz6Var);
                break;
            default:
                g67Var.s(kqVar.b, (c67) kqVar.c, eh6Var, rz6Var);
                break;
        }
    }
}
