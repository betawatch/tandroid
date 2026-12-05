// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class k84 implements kc6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t84 b;

    public /* synthetic */ k84(t84 t84Var, byte b) {
        this.a = b;
        this.b = t84Var;
    }

    @Override // kc6
    public final void invoke(Object obj) {
        byte b = this.a;
        t84 t84Var = this.b;
        om8 om8Var = (om8) obj;
        switch (b) {
            case 2:
                om8Var.K(t84Var.P);
                break;
            default:
                om8Var.C(t84Var.R);
                break;
        }
    }
}
