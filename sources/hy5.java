// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky5 b;

    public /* synthetic */ hy5(ky5 ky5Var, byte b) {
        this.a = b;
        this.b = ky5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky5 ky5Var = this.b;
        switch (b) {
            case 0:
                py5 py5Var = ky5Var.h;
                ThreadLocal threadLocal = py5.I;
                py5Var.R(true);
                break;
            case 1:
                ky5Var.h.u.remove(ky5Var.a.e);
                cm.f3(new hy5(ky5Var, (byte) 3));
                break;
            case 2:
                py5 py5Var2 = ky5Var.h;
                ThreadLocal threadLocal2 = py5.I;
                py5Var2.R(true);
                break;
            default:
                dy5 dy5Var = ky5Var.a;
                v18.f(dy5Var.o).k(v18.b2, dy5Var.e, 1);
                break;
        }
    }
}
