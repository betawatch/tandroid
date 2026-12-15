// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj3 implements pl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ lj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // pl7
    public final void a(int i) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.W1 = i != 0;
                ij7.f1().edit().putBoolean("askAboutContacts", nm3Var.W1).apply();
                nm3Var.C2(false);
                break;
            default:
                nm3Var.W1 = i != 0;
                ij7.f1().edit().putBoolean("askAboutContacts", nm3Var.W1).commit();
                nm3Var.C2(false);
                break;
        }
    }
}
