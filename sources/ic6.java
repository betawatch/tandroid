// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc6 b;

    public /* synthetic */ ic6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 0:
                v11.u(pc6Var.getParentActivity(), ki6.M0(2131745796, null));
                break;
            case 1:
                pc6Var.r.d.requestFocus();
                bm.H3(pc6Var.r.d);
                break;
            default:
                pc6Var.r.d.clearFocus();
                bm.w1(pc6Var.r.d);
                break;
        }
    }
}
