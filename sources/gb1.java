// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb1 implements uu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb1 b;

    public /* synthetic */ gb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                mb1Var.d0 = mb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                mb1Var.fragmentView.invalidate();
                break;
            default:
                mb1Var.G = f / 500.0f;
                mb1Var.fragmentView.invalidate();
                break;
        }
    }
}
