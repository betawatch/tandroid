// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn9 b;

    public /* synthetic */ bn9(fn9 fn9Var, byte b) {
        this.a = b;
        this.b = fn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn9 fn9Var = this.b;
        switch (b) {
            case 0:
                xm9 xm9Var = fn9Var.d;
                if (!xm9Var.m.isEmpty()) {
                    xm9Var.m.clear();
                    xm9Var.s();
                    break;
                }
                break;
            case 1:
                xm9 xm9Var2 = fn9Var.d;
                if (!xm9Var2.n.isEmpty()) {
                    xm9Var2.n.clear();
                    xm9Var2.s();
                    break;
                }
                break;
            case 2:
                xm9 xm9Var3 = fn9Var.d;
                if (!xm9Var3.o.isEmpty()) {
                    xm9Var3.o.clear();
                    xm9Var3.s();
                    break;
                }
                break;
            case 3:
                fn9Var.d.x(wm9.b);
                break;
            case 4:
                fn9Var.d.x(wm9.d);
                break;
            case 5:
                fn9Var.d.x(wm9.e);
                break;
            default:
                ka5 ka5Var = fn9Var.e;
                if (ka5Var != null && !ka5Var.g && !ka5Var.i) {
                    ka5Var.f();
                }
                cn9 cn9Var = fn9Var.h;
                if (cn9Var != null) {
                    cn9Var.run();
                    break;
                }
                break;
        }
    }
}
