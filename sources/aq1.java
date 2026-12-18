// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;

    public /* synthetic */ aq1(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.s();
                break;
            case 1:
                y56Var.s();
                break;
            case 2:
                y56Var.s();
                break;
            case 3:
                r56 r56Var = y56Var.m;
                if (r56Var != null) {
                    cm.w1(r56Var.getContentView());
                    break;
                }
                break;
            case 4:
                r56 r56Var2 = y56Var.m;
                if (r56Var2 != null) {
                    cm.w1(r56Var2.getContentView());
                    break;
                }
                break;
            case 5:
                r56 r56Var3 = y56Var.m;
                if (r56Var3 != null) {
                    cm.w1(r56Var3.getContentView());
                    break;
                }
                break;
            case 6:
                y56Var.s();
                break;
            case 7:
                y56Var.s();
                break;
            default:
                y56Var.v();
                break;
        }
    }
}
