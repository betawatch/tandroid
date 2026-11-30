// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ao5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ ao5(co5 co5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = co5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        co5 co5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                co5Var.h.u.remove(co5Var.a.e);
                gl.d3(new ao5(co5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                vn5 vn5Var = co5Var.a;
                if (!booleanValue) {
                    ep7.f(vn5Var.o).k(ep7.Z1, vn5Var.e, 2);
                    break;
                } else {
                    ep7.f(vn5Var.o).k(ep7.Y1, vn5Var.e, vn5Var.p);
                    break;
                }
        }
    }
}
