// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 implements vl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ mj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // vl7
    public final void a(int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.W1 = i != 0;
                oj7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).apply();
                om3Var.C2(false);
                break;
            default:
                om3Var.W1 = i != 0;
                oj7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).commit();
                om3Var.C2(false);
                break;
        }
    }
}
