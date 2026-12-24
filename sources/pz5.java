// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class pz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ pz5(rz5 rz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = rz5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        rz5 rz5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                rz5Var.h.u.remove(rz5Var.a.e);
                cn.g3(new pz5(rz5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                kz5 kz5Var = rz5Var.a;
                if (!booleanValue) {
                    j38.f(kz5Var.o).k(j38.b2, kz5Var.e, 2);
                    break;
                } else {
                    j38.f(kz5Var.o).k(j38.a2, kz5Var.e, kz5Var.p);
                    break;
                }
        }
    }
}
