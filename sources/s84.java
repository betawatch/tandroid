// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class s84 implements ud6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b94 b;

    public /* synthetic */ s84(b94 b94Var, byte b) {
        this.a = b;
        this.b = b94Var;
    }

    @Override // ud6
    public final void invoke(Object obj) {
        byte b = this.a;
        b94 b94Var = this.b;
        co8 co8Var = (co8) obj;
        switch (b) {
            case 2:
                co8Var.K(b94Var.P);
                break;
            default:
                co8Var.C(b94Var.R);
                break;
        }
    }
}
