// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st5 b;

    public /* synthetic */ pt5(st5 st5Var, byte b) {
        this.a = b;
        this.b = st5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        st5 st5Var = this.b;
        switch (b) {
            case 0:
                xt5 xt5Var = st5Var.h;
                ThreadLocal threadLocal = xt5.I;
                xt5Var.R(true);
                break;
            case 1:
                st5Var.h.u.remove(st5Var.a.e);
                nm.h3(new pt5(st5Var, (byte) 3));
                break;
            case 2:
                xt5 xt5Var2 = st5Var.h;
                ThreadLocal threadLocal2 = xt5.I;
                xt5Var2.R(true);
                break;
            default:
                lt5 lt5Var = st5Var.a;
                yv7.f(lt5Var.o).k(yv7.b2, lt5Var.e, 1);
                break;
        }
    }
}
