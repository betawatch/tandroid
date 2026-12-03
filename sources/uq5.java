// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class uq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq5 b;

    public /* synthetic */ uq5(xq5 xq5Var, byte b) {
        this.a = b;
        this.b = xq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xq5 xq5Var = this.b;
        switch (b) {
            case 0:
                cr5 cr5Var = xq5Var.h;
                ThreadLocal threadLocal = cr5.I;
                cr5Var.R(true);
                break;
            case 1:
                xq5Var.h.u.remove(xq5Var.a.e);
                ol.d3(new uq5(xq5Var, (byte) 3));
                break;
            case 2:
                cr5 cr5Var2 = xq5Var.h;
                ThreadLocal threadLocal2 = cr5.I;
                cr5Var2.R(true);
                break;
            default:
                qq5 qq5Var = xq5Var.a;
                es7.f(qq5Var.o).k(es7.Z1, qq5Var.e, 1);
                break;
        }
    }
}
