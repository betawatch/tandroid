// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h68 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l78 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h68(l78 l78Var, boolean z, byte b) {
        this.a = b;
        this.b = l78Var;
        this.c = z;
    }

    @Override // rv3
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                v68 v68Var = l78Var.Z0;
                if (l1bVar == l78Var.f1) {
                    l78Var.f1 = null;
                    if (!z2) {
                        v68Var.setVisibility(8);
                        hh8.e(l78Var.i1).g();
                        v68Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                d68 d68Var = l78Var.N0;
                if (l1bVar == l78Var.Y0) {
                    l78Var.Y0 = null;
                    if (!z2) {
                        d68Var.setVisibility(8);
                    }
                    d68Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
