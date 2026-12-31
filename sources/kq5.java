// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq5 b;

    public /* synthetic */ kq5(nq5 nq5Var, byte b) {
        this.a = b;
        this.b = nq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nq5 nq5Var = this.b;
        switch (b) {
            case 0:
                sq5 sq5Var = nq5Var.h;
                ThreadLocal threadLocal = sq5.I;
                sq5Var.R(true);
                break;
            case 1:
                nq5Var.h.u.remove(nq5Var.a.e);
                pm.h3(new kq5(nq5Var, (byte) 3));
                break;
            case 2:
                sq5 sq5Var2 = nq5Var.h;
                ThreadLocal threadLocal2 = sq5.I;
                sq5Var2.R(true);
                break;
            default:
                gq5 gq5Var = nq5Var.a;
                ws7.f(gq5Var.o).k(ws7.b2, gq5Var.e, 1);
                break;
        }
    }
}
