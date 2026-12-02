// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class a37 implements ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp b;
    public final /* synthetic */ od6 c;
    public final /* synthetic */ mw6 d;

    public /* synthetic */ a37(jp jpVar, od6 od6Var, mw6 mw6Var, byte b) {
        this.a = b;
        this.b = jpVar;
        this.c = od6Var;
        this.d = mw6Var;
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        mw6 mw6Var = this.d;
        od6 od6Var = this.c;
        jp jpVar = this.b;
        c37 c37Var = (c37) obj;
        switch (b) {
            case 0:
                c37Var.u(jpVar.b, (y27) jpVar.c, od6Var, mw6Var);
                break;
            default:
                c37Var.s(jpVar.b, (y27) jpVar.c, od6Var, mw6Var);
                break;
        }
    }
}
