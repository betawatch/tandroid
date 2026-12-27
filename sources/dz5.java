// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz5 b;

    public /* synthetic */ dz5(gz5 gz5Var, byte b) {
        this.a = b;
        this.b = gz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gz5 gz5Var = this.b;
        switch (b) {
            case 0:
                lz5 lz5Var = gz5Var.h;
                ThreadLocal threadLocal = lz5.I;
                lz5Var.R(true);
                break;
            case 1:
                gz5Var.h.u.remove(gz5Var.a.e);
                an.h3(new dz5(gz5Var, (byte) 3));
                break;
            case 2:
                lz5 lz5Var2 = gz5Var.h;
                ThreadLocal threadLocal2 = lz5.I;
                lz5Var2.R(true);
                break;
            default:
                zy5 zy5Var = gz5Var.a;
                q28.f(zy5Var.o).k(q28.b2, zy5Var.e, 1);
                break;
        }
    }
}
