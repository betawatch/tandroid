// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class iy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ iy5(ky5 ky5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = ky5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        ky5 ky5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ky5Var.h.u.remove(ky5Var.a.e);
                cm.f3(new iy5(ky5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                dy5 dy5Var = ky5Var.a;
                if (!booleanValue) {
                    v18.f(dy5Var.o).k(v18.b2, dy5Var.e, 2);
                    break;
                } else {
                    v18.f(dy5Var.o).k(v18.a2, dy5Var.e, dy5Var.p);
                    break;
                }
        }
    }
}
