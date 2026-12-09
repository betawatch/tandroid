// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj3 implements fl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ aj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // fl7
    public final void a(int i) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.W1 = i != 0;
                xi7.f1().edit().putBoolean("askAboutContacts", bm3Var.W1).apply();
                bm3Var.B2(false);
                break;
            default:
                bm3Var.W1 = i != 0;
                xi7.f1().edit().putBoolean("askAboutContacts", bm3Var.W1).commit();
                bm3Var.B2(false);
                break;
        }
    }
}
