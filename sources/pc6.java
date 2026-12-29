// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc6 b;

    public /* synthetic */ pc6(wc6 wc6Var, byte b) {
        this.a = b;
        this.b = wc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wc6 wc6Var = this.b;
        switch (b) {
            case 0:
                f21.u(wc6Var.getParentActivity(), fj6.M0(2131745685, null));
                break;
            case 1:
                wc6Var.r.d.requestFocus();
                nm.J3(wc6Var.r.d);
                break;
            default:
                wc6Var.r.d.clearFocus();
                nm.x1(wc6Var.r.d);
                break;
        }
    }
}
