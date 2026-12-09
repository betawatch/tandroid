// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q36 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek8 b;

    public /* synthetic */ q36(ek8 ek8Var, byte b) {
        this.a = b;
        this.b = ek8Var;
    }

    @Override // vv2
    public final void accept(Object obj) {
        byte b = this.a;
        ek8 ek8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ek8Var.g0(num);
                break;
            default:
                ek8Var.f0(num);
                break;
        }
    }
}
