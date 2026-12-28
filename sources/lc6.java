// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;

    public /* synthetic */ lc6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                e21.u(sc6Var.getParentActivity(), ki6.M0(2131745718, null));
                break;
            case 1:
                sc6Var.r.d.requestFocus();
                nm.J3(sc6Var.r.d);
                break;
            default:
                sc6Var.r.d.clearFocus();
                nm.x1(sc6Var.r.d);
                break;
        }
    }
}
