// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class oz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz5 b;

    public /* synthetic */ oz5(rz5 rz5Var, byte b) {
        this.a = b;
        this.b = rz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz5 rz5Var = this.b;
        switch (b) {
            case 0:
                wz5 wz5Var = rz5Var.h;
                ThreadLocal threadLocal = wz5.I;
                wz5Var.R(true);
                break;
            case 1:
                rz5Var.h.u.remove(rz5Var.a.e);
                cn.g3(new oz5(rz5Var, (byte) 3));
                break;
            case 2:
                wz5 wz5Var2 = rz5Var.h;
                ThreadLocal threadLocal2 = wz5.I;
                wz5Var2.R(true);
                break;
            default:
                kz5 kz5Var = rz5Var.a;
                j38.f(kz5Var.o).k(j38.b2, kz5Var.e, 1);
                break;
        }
    }
}
