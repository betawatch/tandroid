// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class q74 implements fb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z74 b;

    public /* synthetic */ q74(z74 z74Var, byte b) {
        this.a = b;
        this.b = z74Var;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        z74 z74Var = this.b;
        pk8 pk8Var = (pk8) obj;
        switch (b) {
            case 2:
                pk8Var.K(z74Var.P);
                break;
            default:
                pk8Var.C(z74Var.R);
                break;
        }
    }
}
