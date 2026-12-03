// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s96 b;

    public /* synthetic */ l96(s96 s96Var, byte b) {
        this.a = b;
        this.b = s96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s96 s96Var = this.b;
        switch (b) {
            case 0:
                k11.u(s96Var.getParentActivity(), of6.M0(2131745870, null));
                break;
            case 1:
                s96Var.r.d.requestFocus();
                ol.F3(s96Var.r.d);
                break;
            default:
                s96Var.r.d.clearFocus();
                ol.u1(s96Var.r.d);
                break;
        }
    }
}
