// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;

    public /* synthetic */ sq1(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                y66Var.s();
                break;
            case 1:
                y66Var.s();
                break;
            case 2:
                y66Var.I0 = false;
                Runnable runnable = y66Var.p;
                if (runnable != null) {
                    y66Var.p = null;
                    runnable.run();
                    break;
                }
                break;
            case 3:
                y66Var.s();
                break;
            case 4:
                r66 r66Var = y66Var.m;
                if (r66Var != null) {
                    an.x1(r66Var.getContentView());
                    break;
                }
                break;
            case 5:
                r66 r66Var2 = y66Var.m;
                if (r66Var2 != null) {
                    an.x1(r66Var2.getContentView());
                    break;
                }
                break;
            case 6:
                r66 r66Var3 = y66Var.m;
                if (r66Var3 != null) {
                    an.x1(r66Var3.getContentView());
                    break;
                }
                break;
            case 7:
                y66Var.s();
                break;
            case 8:
                y66Var.s();
                break;
            default:
                y66Var.v();
                break;
        }
    }
}
