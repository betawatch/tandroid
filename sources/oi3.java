// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi3 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ oi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // ij7
    public final void a(int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.W1 = i != 0;
                zg7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).apply();
                rl3Var.C2(false);
                break;
            default:
                rl3Var.W1 = i != 0;
                zg7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).commit();
                rl3Var.C2(false);
                break;
        }
    }
}
