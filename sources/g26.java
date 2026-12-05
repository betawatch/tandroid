// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g26 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri8 b;

    public /* synthetic */ g26(ri8 ri8Var, byte b) {
        this.a = b;
        this.b = ri8Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        ri8 ri8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ri8Var.o0(num);
                break;
            default:
                ri8Var.n0(num);
                break;
        }
    }
}
