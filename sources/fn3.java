// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn3 implements xs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ fn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override // xs7
    public final void a(int i) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.Z1 = i != 0;
                pq7.g1().edit().putBoolean("askAboutContacts", gq3Var.Z1).apply();
                gq3Var.J2(false);
                break;
            default:
                gq3Var.Z1 = i != 0;
                pq7.g1().edit().putBoolean("askAboutContacts", gq3Var.Z1).commit();
                gq3Var.J2(false);
                break;
        }
    }
}
