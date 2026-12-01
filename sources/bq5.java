// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ bq5(dq5 dq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = dq5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        dq5 dq5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                dq5Var.h.u.remove(dq5Var.a.e);
                gl.d3(new bq5(dq5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                wp5 wp5Var = dq5Var.a;
                if (!booleanValue) {
                    nr7.f(wp5Var.o).k(nr7.Z1, wp5Var.e, 2);
                    break;
                } else {
                    nr7.f(wp5Var.o).k(nr7.Y1, wp5Var.e, wp5Var.p);
                    break;
                }
        }
    }
}
