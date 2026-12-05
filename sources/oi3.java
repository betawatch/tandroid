// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi3 implements tj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ oi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // tj7
    public final void a(int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.W1 = i != 0;
                kh7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).apply();
                rl3Var.C2(false);
                break;
            default:
                rl3Var.W1 = i != 0;
                kh7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).commit();
                rl3Var.C2(false);
                break;
        }
    }
}
