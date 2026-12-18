// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am3 implements lr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ am3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // lr7
    public final void a(int i) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.Z1 = i != 0;
                ep7.f1().edit().putBoolean("askAboutContacts", bp3Var.Z1).apply();
                bp3Var.J2(false);
                break;
            default:
                bp3Var.Z1 = i != 0;
                ep7.f1().edit().putBoolean("askAboutContacts", bp3Var.Z1).commit();
                bp3Var.J2(false);
                break;
        }
    }
}
