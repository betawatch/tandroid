// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ qt5(st5 st5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = st5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        st5 st5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                st5Var.h.u.remove(st5Var.a.e);
                nm.h3(new qt5(st5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                lt5 lt5Var = st5Var.a;
                if (!booleanValue) {
                    yv7.f(lt5Var.o).k(yv7.b2, lt5Var.e, 2);
                    break;
                } else {
                    yv7.f(lt5Var.o).k(yv7.a2, lt5Var.e, lt5Var.p);
                    break;
                }
        }
    }
}
