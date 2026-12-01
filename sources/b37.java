// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class b37 implements ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp b;
    public final /* synthetic */ pd6 c;
    public final /* synthetic */ nw6 d;

    public /* synthetic */ b37(jp jpVar, pd6 pd6Var, nw6 nw6Var, byte b) {
        this.a = b;
        this.b = jpVar;
        this.c = pd6Var;
        this.d = nw6Var;
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        nw6 nw6Var = this.d;
        pd6 pd6Var = this.c;
        jp jpVar = this.b;
        d37 d37Var = (d37) obj;
        switch (b) {
            case 0:
                d37Var.u(jpVar.b, (z27) jpVar.c, pd6Var, nw6Var);
                break;
            default:
                d37Var.s(jpVar.b, (z27) jpVar.c, pd6Var, nw6Var);
                break;
        }
    }
}
