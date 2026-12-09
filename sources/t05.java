// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t05 implements cv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w05 b;

    public /* synthetic */ t05(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.b(f / 1000.0f);
                break;
            default:
                w05Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
