// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lc7 implements ey2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr b;
    public final /* synthetic */ in6 c;
    public final /* synthetic */ b67 d;

    public /* synthetic */ lc7(jr jrVar, in6 in6Var, b67 b67Var, byte b) {
        this.a = b;
        this.b = jrVar;
        this.c = in6Var;
        this.d = b67Var;
    }

    @Override // ey2
    public final void accept(Object obj) {
        byte b = this.a;
        b67 b67Var = this.d;
        in6 in6Var = this.c;
        jr jrVar = this.b;
        nc7 nc7Var = (nc7) obj;
        switch (b) {
            case 0:
                nc7Var.v(jrVar.b, (jc7) jrVar.c, in6Var, b67Var);
                break;
            default:
                nc7Var.t(jrVar.b, (jc7) jrVar.c, in6Var, b67Var);
                break;
        }
    }
}
