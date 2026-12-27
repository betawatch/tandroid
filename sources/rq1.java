// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w66 b;

    public /* synthetic */ rq1(w66 w66Var, byte b) {
        this.a = b;
        this.b = w66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w66 w66Var = this.b;
        switch (b) {
            case 0:
                w66Var.s();
                break;
            case 1:
                w66Var.s();
                break;
            case 2:
                w66Var.I0 = false;
                Runnable runnable = w66Var.p;
                if (runnable != null) {
                    w66Var.p = null;
                    runnable.run();
                    break;
                }
                break;
            case 3:
                w66Var.s();
                break;
            case 4:
                p66 p66Var = w66Var.m;
                if (p66Var != null) {
                    an.x1(p66Var.getContentView());
                    break;
                }
                break;
            case 5:
                p66 p66Var2 = w66Var.m;
                if (p66Var2 != null) {
                    an.x1(p66Var2.getContentView());
                    break;
                }
                break;
            case 6:
                p66 p66Var3 = w66Var.m;
                if (p66Var3 != null) {
                    an.x1(p66Var3.getContentView());
                    break;
                }
                break;
            case 7:
                w66Var.s();
                break;
            case 8:
                w66Var.s();
                break;
            default:
                w66Var.v();
                break;
        }
    }
}
