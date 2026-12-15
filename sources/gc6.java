// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc6 b;

    public /* synthetic */ gc6(nc6 nc6Var, byte b) {
        this.a = b;
        this.b = nc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nc6 nc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(nc6Var.getParentActivity(), ii6.M0(2131745796, null));
                break;
            case 1:
                nc6Var.r.d.requestFocus();
                bm.H3(nc6Var.r.d);
                break;
            default:
                nc6Var.r.d.clearFocus();
                bm.w1(nc6Var.r.d);
                break;
        }
    }
}
