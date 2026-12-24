// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj3 implements xm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ lj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // xm7
    public final void a(int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.W1 = i != 0;
                pk7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).apply();
                om3Var.C2(false);
                break;
            default:
                om3Var.W1 = i != 0;
                pk7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).commit();
                om3Var.C2(false);
                break;
        }
    }
}
