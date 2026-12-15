// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw3 b;

    public /* synthetic */ mw0(vw3 vw3Var, byte b) {
        this.a = b;
        this.b = vw3Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(vw3Var);
                bm.g3((Runnable) obj, 80L);
                break;
            default:
                vw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
