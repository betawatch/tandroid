// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class o68 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o68(q78 q78Var, boolean z, byte b) {
        this.a = b;
        this.b = q78Var;
        this.c = z;
    }

    @Override // fw3
    public final void a(sza szaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                b78 b78Var = q78Var.c1;
                if (szaVar == q78Var.i1) {
                    q78Var.i1 = null;
                    if (!z2) {
                        b78Var.setVisibility(8);
                        fh8.e(q78Var.l1).g();
                        b78Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                k68 k68Var = q78Var.Q0;
                if (szaVar == q78Var.b1) {
                    q78Var.b1 = null;
                    if (!z2) {
                        k68Var.setVisibility(8);
                    }
                    k68Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
