// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
