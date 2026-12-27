// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt9 b;

    public /* synthetic */ ot9(tt9 tt9Var, byte b) {
        this.a = b;
        this.b = tt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tt9 tt9Var = this.b;
        switch (b) {
            case 0:
                kt9 kt9Var = tt9Var.d;
                if (!kt9Var.l.isEmpty()) {
                    kt9Var.l.clear();
                    kt9Var.r();
                    break;
                }
                break;
            case 1:
                kt9 kt9Var2 = tt9Var.d;
                if (!kt9Var2.m.isEmpty()) {
                    kt9Var2.m.clear();
                    kt9Var2.r();
                    break;
                }
                break;
            case 2:
                kt9 kt9Var3 = tt9Var.d;
                if (!kt9Var3.n.isEmpty()) {
                    kt9Var3.n.clear();
                    kt9Var3.r();
                    break;
                }
                break;
            case 3:
                tt9Var.d.w(jt9.b);
                break;
            case 4:
                tt9Var.d.w(jt9.d);
                break;
            case 5:
                tt9Var.d.w(jt9.e);
                break;
            default:
                le5 le5Var = tt9Var.e;
                if (le5Var != null && !le5Var.g && !le5Var.i) {
                    le5Var.f();
                }
                pt9 pt9Var = tt9Var.h;
                if (pt9Var != null) {
                    pt9Var.run();
                    break;
                }
                break;
        }
    }
}
