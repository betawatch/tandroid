// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a82 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a82(x82 x82Var, int i, byte b) {
        this.a = b;
        this.b = x82Var;
        this.c = i;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.v0(i, (ap8) obj);
                break;
            default:
                x82Var.v0(i, new fp8((String) obj));
                break;
        }
    }
}
