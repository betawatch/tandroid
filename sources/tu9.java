// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu9 b;

    public /* synthetic */ tu9(xu9 xu9Var, byte b) {
        this.a = b;
        this.b = xu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xu9 xu9Var = this.b;
        switch (b) {
            case 0:
                pu9 pu9Var = xu9Var.d;
                if (!pu9Var.l.isEmpty()) {
                    pu9Var.l.clear();
                    pu9Var.r();
                    break;
                }
                break;
            case 1:
                pu9 pu9Var2 = xu9Var.d;
                if (!pu9Var2.m.isEmpty()) {
                    pu9Var2.m.clear();
                    pu9Var2.r();
                    break;
                }
                break;
            case 2:
                pu9 pu9Var3 = xu9Var.d;
                if (!pu9Var3.n.isEmpty()) {
                    pu9Var3.n.clear();
                    pu9Var3.r();
                    break;
                }
                break;
            case 3:
                xu9Var.d.w(ou9.b);
                break;
            case 4:
                xu9Var.d.w(ou9.d);
                break;
            case 5:
                xu9Var.d.w(ou9.e);
                break;
            default:
                te5 te5Var = xu9Var.e;
                if (te5Var != null && !te5Var.g && !te5Var.i) {
                    te5Var.f();
                }
                uu9 uu9Var = xu9Var.h;
                if (uu9Var != null) {
                    uu9Var.run();
                    break;
                }
                break;
        }
    }
}
