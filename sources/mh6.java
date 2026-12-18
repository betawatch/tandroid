// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th6 b;

    public /* synthetic */ mh6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                l21.u(th6Var.getParentActivity(), on6.M0(2131745760, null));
                break;
            case 1:
                th6Var.r.d.requestFocus();
                cm.H3(th6Var.r.d);
                break;
            default:
                th6Var.r.d.clearFocus();
                cm.w1(th6Var.r.d);
                break;
        }
    }
}
