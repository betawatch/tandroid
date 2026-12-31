// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p68 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t68 b;

    public /* synthetic */ p68(t68 t68Var, byte b) {
        this.a = b;
        this.b = t68Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        t68 t68Var = this.b;
        switch (b) {
            case 0:
                t68Var.c(true);
                t68Var.U.V1(null, 0, true);
                break;
            default:
                t68Var.c(true);
                t68Var.U.finishFragment();
                break;
        }
    }
}
