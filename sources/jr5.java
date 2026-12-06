// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class jr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr5 b;

    public /* synthetic */ jr5(mr5 mr5Var, byte b) {
        this.a = b;
        this.b = mr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mr5 mr5Var = this.b;
        switch (b) {
            case 0:
                rr5 rr5Var = mr5Var.h;
                ThreadLocal threadLocal = rr5.I;
                rr5Var.R(true);
                break;
            case 1:
                mr5Var.h.u.remove(mr5Var.a.e);
                ul.e3(new jr5(mr5Var, (byte) 3));
                break;
            case 2:
                rr5 rr5Var2 = mr5Var.h;
                ThreadLocal threadLocal2 = rr5.I;
                rr5Var2.R(true);
                break;
            default:
                fr5 fr5Var = mr5Var.a;
                yt7.f(fr5Var.o).k(yt7.b2, fr5Var.e, 1);
                break;
        }
    }
}
