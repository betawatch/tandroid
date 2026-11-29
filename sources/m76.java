// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t76 b;

    public /* synthetic */ m76(t76 t76Var, byte b) {
        this.a = b;
        this.b = t76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t76 t76Var = this.b;
        switch (b) {
            case 0:
                m11.u(t76Var.getParentActivity(), nd6.M0(2131745851, null));
                break;
            case 1:
                t76Var.r.d.requestFocus();
                hm.E3(t76Var.r.d);
                break;
            default:
                t76Var.r.d.clearFocus();
                hm.t1(t76Var.r.d);
                break;
        }
    }
}
