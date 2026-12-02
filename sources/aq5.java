// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class aq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ aq5(cq5 cq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = cq5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        cq5 cq5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                cq5Var.h.u.remove(cq5Var.a.e);
                gl.d3(new aq5(cq5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                vp5 vp5Var = cq5Var.a;
                if (!booleanValue) {
                    or7.f(vp5Var.o).k(or7.Z1, vp5Var.e, 2);
                    break;
                } else {
                    or7.f(vp5Var.o).k(or7.Y1, vp5Var.e, vp5Var.p);
                    break;
                }
        }
    }
}
