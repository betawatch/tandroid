// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq5 b;

    public /* synthetic */ tq5(wq5 wq5Var, byte b) {
        this.a = b;
        this.b = wq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wq5 wq5Var = this.b;
        switch (b) {
            case 0:
                br5 br5Var = wq5Var.h;
                ThreadLocal threadLocal = br5.I;
                br5Var.R(true);
                break;
            case 1:
                wq5Var.h.u.remove(wq5Var.a.e);
                ol.d3(new tq5(wq5Var, (byte) 3));
                break;
            case 2:
                br5 br5Var2 = wq5Var.h;
                ThreadLocal threadLocal2 = br5.I;
                br5Var2.R(true);
                break;
            default:
                pq5 pq5Var = wq5Var.a;
                ds7.f(pq5Var.o).k(ds7.Z1, pq5Var.e, 1);
                break;
        }
    }
}
