// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class td9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd9 b;

    public /* synthetic */ td9(xd9 xd9Var, byte b) {
        this.a = b;
        this.b = xd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xd9 xd9Var = this.b;
        switch (b) {
            case 0:
                pd9 pd9Var = xd9Var.d;
                if (!pd9Var.m.isEmpty()) {
                    pd9Var.m.clear();
                    pd9Var.s();
                    break;
                }
                break;
            case 1:
                pd9 pd9Var2 = xd9Var.d;
                if (!pd9Var2.n.isEmpty()) {
                    pd9Var2.n.clear();
                    pd9Var2.s();
                    break;
                }
                break;
            case 2:
                pd9 pd9Var3 = xd9Var.d;
                if (!pd9Var3.o.isEmpty()) {
                    pd9Var3.o.clear();
                    pd9Var3.s();
                    break;
                }
                break;
            case 3:
                xd9Var.d.x(od9.b);
                break;
            case 4:
                xd9Var.d.x(od9.d);
                break;
            case 5:
                xd9Var.d.x(od9.e);
                break;
            default:
                u55 u55Var = xd9Var.e;
                if (u55Var != null && !u55Var.g && !u55Var.i) {
                    u55Var.f();
                }
                ud9 ud9Var = xd9Var.h;
                if (ud9Var != null) {
                    ud9Var.run();
                    break;
                }
                break;
        }
    }
}
