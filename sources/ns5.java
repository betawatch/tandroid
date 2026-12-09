// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ns5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs5 b;

    public /* synthetic */ ns5(qs5 qs5Var, byte b) {
        this.a = b;
        this.b = qs5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs5 qs5Var = this.b;
        switch (b) {
            case 0:
                vs5 vs5Var = qs5Var.h;
                ThreadLocal threadLocal = vs5.I;
                vs5Var.R(true);
                break;
            case 1:
                qs5Var.h.u.remove(qs5Var.a.e);
                bm.f3(new ns5(qs5Var, (byte) 3));
                break;
            case 2:
                vs5 vs5Var2 = qs5Var.h;
                ThreadLocal threadLocal2 = vs5.I;
                vs5Var2.R(true);
                break;
            default:
                js5 js5Var = qs5Var.a;
                dv7.f(js5Var.o).k(dv7.b2, js5Var.e, 1);
                break;
        }
    }
}
