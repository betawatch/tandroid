// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class st5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ st5(ut5 ut5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        ut5 ut5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ut5Var.h.u.remove(ut5Var.a.e);
                nm.h3(new st5(ut5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                nt5 nt5Var = ut5Var.a;
                if (!booleanValue) {
                    ex7.f(nt5Var.o).k(ex7.b2, nt5Var.e, 2);
                    break;
                } else {
                    ex7.f(nt5Var.o).k(ex7.a2, nt5Var.e, nt5Var.p);
                    break;
                }
        }
    }
}
