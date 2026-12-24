// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo9 b;

    public /* synthetic */ ao9(fo9 fo9Var, byte b) {
        this.a = b;
        this.b = fo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo9 fo9Var = this.b;
        switch (b) {
            case 0:
                wn9 wn9Var = fo9Var.d;
                if (!wn9Var.l.isEmpty()) {
                    wn9Var.l.clear();
                    wn9Var.r();
                    break;
                }
                break;
            case 1:
                wn9 wn9Var2 = fo9Var.d;
                if (!wn9Var2.m.isEmpty()) {
                    wn9Var2.m.clear();
                    wn9Var2.r();
                    break;
                }
                break;
            case 2:
                wn9 wn9Var3 = fo9Var.d;
                if (!wn9Var3.n.isEmpty()) {
                    wn9Var3.n.clear();
                    wn9Var3.r();
                    break;
                }
                break;
            case 3:
                fo9Var.d.w(vn9.b);
                break;
            case 4:
                fo9Var.d.w(vn9.d);
                break;
            case 5:
                fo9Var.d.w(vn9.e);
                break;
            default:
                e95 e95Var = fo9Var.e;
                if (e95Var != null && !e95Var.g && !e95Var.i) {
                    e95Var.f();
                }
                bo9 bo9Var = fo9Var.h;
                if (bo9Var != null) {
                    bo9Var.run();
                    break;
                }
                break;
        }
    }
}
