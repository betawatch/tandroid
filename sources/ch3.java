// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch3 implements oh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ ch3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // oh7
    public final void a(int i) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.W1 = i != 0;
                ef7.f1().edit().putBoolean("askAboutContacts", gk3Var.W1).apply();
                gk3Var.B2(false);
                break;
            default:
                gk3Var.W1 = i != 0;
                ef7.f1().edit().putBoolean("askAboutContacts", gk3Var.W1).commit();
                gk3Var.B2(false);
                break;
        }
    }
}
