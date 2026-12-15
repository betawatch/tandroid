// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc6 b;

    public /* synthetic */ fc6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(mc6Var.getParentActivity(), hi6.M0(2131745796, null));
                break;
            case 1:
                mc6Var.r.d.requestFocus();
                bm.H3(mc6Var.r.d);
                break;
            default:
                mc6Var.r.d.clearFocus();
                bm.w1(mc6Var.r.d);
                break;
        }
    }
}
