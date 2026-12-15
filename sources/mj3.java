// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 implements tl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ mj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // tl7
    public final void a(int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.W1 = i != 0;
                mj7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).apply();
                om3Var.C2(false);
                break;
            default:
                om3Var.W1 = i != 0;
                mj7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).commit();
                om3Var.C2(false);
                break;
        }
    }
}
