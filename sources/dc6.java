// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc6 b;

    public /* synthetic */ dc6(kc6 kc6Var, byte b) {
        this.a = b;
        this.b = kc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc6 kc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(kc6Var.getParentActivity(), fi6.M0(2131745796, null));
                break;
            case 1:
                kc6Var.r.d.requestFocus();
                bm.H3(kc6Var.r.d);
                break;
            default:
                kc6Var.r.d.clearFocus();
                bm.w1(kc6Var.r.d);
                break;
        }
    }
}
