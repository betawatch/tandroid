// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class aq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq5 b;

    public /* synthetic */ aq5(dq5 dq5Var, byte b) {
        this.a = b;
        this.b = dq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq5 dq5Var = this.b;
        switch (b) {
            case 0:
                iq5 iq5Var = dq5Var.h;
                ThreadLocal threadLocal = iq5.I;
                iq5Var.Q(true);
                break;
            case 1:
                dq5Var.h.u.remove(dq5Var.a.e);
                gl.d3(new aq5(dq5Var, (byte) 3));
                break;
            case 2:
                iq5 iq5Var2 = dq5Var.h;
                ThreadLocal threadLocal2 = iq5.I;
                iq5Var2.Q(true);
                break;
            default:
                wp5 wp5Var = dq5Var.a;
                nr7.f(wp5Var.o).k(nr7.Z1, wp5Var.e, 1);
                break;
        }
    }
}
