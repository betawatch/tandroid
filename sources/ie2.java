// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne2 b;

    public /* synthetic */ ie2(ne2 ne2Var, byte b) {
        this.a = b;
        this.b = ne2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ne2 ne2Var = this.b;
        switch (b) {
            case 0:
                yv7.f(ne2Var.C.a).k(yv7.x2, Long.valueOf(ne2Var.c), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ne2Var.E = false;
                ne2Var.d();
                yv7.f(ne2Var.C.a).k(yv7.D2, new Object[0]);
                break;
            case 2:
            default:
                ne2Var.e();
                break;
        }
    }
}
