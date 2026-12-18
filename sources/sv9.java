// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ sv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yy9 yy9Var = yv9Var.P2;
                if (yy9Var != null && yv9Var.j2 != null) {
                    yv9Var.Q2 = true;
                    yy9Var.b().a.m(false);
                    try {
                        yv9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((jx9) yv9Var.j2).a(yv9Var, yv9Var.P2, true);
                    break;
                }
                break;
            case 1:
                yv9Var.L();
                break;
            default:
                yv9Var.Q();
                break;
        }
    }
}
