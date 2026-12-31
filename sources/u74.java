// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class u74 implements mb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e84 b;

    public /* synthetic */ u74(e84 e84Var, byte b) {
        this.a = b;
        this.b = e84Var;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        byte b = this.a;
        e84 e84Var = this.b;
        ll8 ll8Var = (ll8) obj;
        switch (b) {
            case 2:
                ll8Var.L(e84Var.P);
                break;
            default:
                ll8Var.C(e84Var.R);
                break;
        }
    }
}
