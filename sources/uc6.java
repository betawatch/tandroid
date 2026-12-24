// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd6 b;

    public /* synthetic */ uc6(bd6 bd6Var, byte b) {
        this.a = b;
        this.b = bd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bd6 bd6Var = this.b;
        switch (b) {
            case 0:
                s11.u(bd6Var.getParentActivity(), wi6.M0(2131745746, null));
                break;
            case 1:
                bd6Var.r.d.requestFocus();
                bm.I3(bd6Var.r.d);
                break;
            default:
                bd6Var.r.d.clearFocus();
                bm.x1(bd6Var.r.d);
                break;
        }
    }
}
