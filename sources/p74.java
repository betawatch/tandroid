// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class p74 implements fb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y74 b;

    public /* synthetic */ p74(y74 y74Var, byte b) {
        this.a = b;
        this.b = y74Var;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        y74 y74Var = this.b;
        rk8 rk8Var = (rk8) obj;
        switch (b) {
            case 2:
                rk8Var.K(y74Var.P);
                break;
            default:
                rk8Var.C(y74Var.R);
                break;
        }
    }
}
