// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi3 implements hj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ oi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // hj7
    public final void a(int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.W1 = i != 0;
                yg7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).apply();
                rl3Var.C2(false);
                break;
            default:
                rl3Var.W1 = i != 0;
                yg7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).commit();
                rl3Var.C2(false);
                break;
        }
    }
}
