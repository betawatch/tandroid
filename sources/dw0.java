// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw3 b;

    public /* synthetic */ dw0(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                pl.v1(bw3Var);
                pl.f3((Runnable) obj, 80L);
                break;
            default:
                bw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
