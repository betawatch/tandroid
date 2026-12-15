// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mlc implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlc b;

    public /* synthetic */ mlc(rlc rlcVar, byte b) {
        this.a = b;
        this.b = rlcVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        rlc rlcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                rlcVar.dismiss();
                break;
            default:
                rlcVar.e2 = (String) obj;
                xta xtaVar = rlcVar.l2;
                bm.r(xtaVar);
                bm.g3(xtaVar, 350L);
                break;
        }
    }
}
