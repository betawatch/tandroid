// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb8 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib8 b;

    public /* synthetic */ eb8(ib8 ib8Var, byte b) {
        this.a = b;
        this.b = ib8Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ib8 ib8Var = this.b;
        switch (b) {
            case 0:
                ib8Var.c(true);
                ib8Var.U.V1(null, 0, true);
                break;
            default:
                ib8Var.c(true);
                ib8Var.U.finishFragment();
                break;
        }
    }
}
