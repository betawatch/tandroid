// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;

    public /* synthetic */ r66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                n01.u(y66Var.getParentActivity(), sc6.M0(2131745875, null));
                break;
            case 1:
                y66Var.r.d.requestFocus();
                gl.F3(y66Var.r.d);
                break;
            default:
                y66Var.r.d.clearFocus();
                gl.u1(y66Var.r.d);
                break;
        }
    }
}
