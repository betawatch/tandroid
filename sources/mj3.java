// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 implements sl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ mj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // sl7
    public final void a(int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.W1 = i != 0;
                lj7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).apply();
                om3Var.C2(false);
                break;
            default:
                om3Var.W1 = i != 0;
                lj7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).commit();
                om3Var.C2(false);
                break;
        }
    }
}
