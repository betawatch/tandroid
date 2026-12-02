// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
