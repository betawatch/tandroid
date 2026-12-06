// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui3 implements zj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ ui3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // zj7
    public final void a(int i) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.W1 = i != 0;
                qh7.f1().edit().putBoolean("askAboutContacts", xl3Var.W1).apply();
                xl3Var.B2(false);
                break;
            default:
                xl3Var.W1 = i != 0;
                qh7.f1().edit().putBoolean("askAboutContacts", xl3Var.W1).commit();
                xl3Var.B2(false);
                break;
        }
    }
}
