// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class r84 implements ud6, uv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ r84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // uv2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        po8 po8Var = (po8) obj;
        switch (b) {
            case 1:
                po8Var.d(f);
                break;
            default:
                po8Var.R(f);
                break;
        }
    }

    @Override // ud6
    public final void invoke(Object obj) {
        ((co8) obj).q(this.b);
    }
}
