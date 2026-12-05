// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class j84 implements kc6, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ j84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        bn8 bn8Var = (bn8) obj;
        switch (b) {
            case 1:
                bn8Var.e(f);
                break;
            default:
                bn8Var.R(f);
                break;
        }
    }

    @Override // kc6
    public final void invoke(Object obj) {
        ((om8) obj).q(this.b);
    }
}
