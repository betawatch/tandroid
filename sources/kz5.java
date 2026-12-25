// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz5 b;

    public /* synthetic */ kz5(nz5 nz5Var, byte b) {
        this.a = b;
        this.b = nz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nz5 nz5Var = this.b;
        switch (b) {
            case 0:
                sz5 sz5Var = nz5Var.h;
                ThreadLocal threadLocal = sz5.I;
                sz5Var.R(true);
                break;
            case 1:
                nz5Var.h.u.remove(nz5Var.a.e);
                cn.g3(new kz5(nz5Var, (byte) 3));
                break;
            case 2:
                sz5 sz5Var2 = nz5Var.h;
                ThreadLocal threadLocal2 = sz5.I;
                sz5Var2.R(true);
                break;
            default:
                gz5 gz5Var = nz5Var.a;
                v28.f(gz5Var.o).k(v28.b2, gz5Var.e, 1);
                break;
        }
    }
}
