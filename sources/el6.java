// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko6 b;

    public /* synthetic */ el6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.b[ko6Var.a].d();
                ko6Var.z1(true, true);
                break;
            default:
                ko6Var.o0 = true;
                if (ko6Var.a != 0) {
                    ko6Var.L1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
