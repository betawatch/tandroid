// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ns5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ ns5(ps5 ps5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = ps5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        ps5 ps5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ps5Var.h.u.remove(ps5Var.a.e);
                am.f3(new ns5(ps5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                is5 is5Var = ps5Var.a;
                if (!booleanValue) {
                    ru7.f(is5Var.o).k(ru7.b2, is5Var.e, 2);
                    break;
                } else {
                    ru7.f(is5Var.o).k(ru7.a2, is5Var.e, is5Var.p);
                    break;
                }
        }
    }
}
