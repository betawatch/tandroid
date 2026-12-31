// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni6 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl6 b;

    public /* synthetic */ ni6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.b[tl6Var.a].d();
                tl6Var.O1(true, true);
                break;
            default:
                tl6Var.r0 = true;
                if (tl6Var.a != 0) {
                    tl6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
