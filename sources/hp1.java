// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h16 b;

    public /* synthetic */ hp1(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                h16Var.s();
                break;
            case 1:
                h16Var.s();
                break;
            case 2:
                h16Var.I0 = false;
                Runnable runnable = h16Var.p;
                if (runnable != null) {
                    h16Var.p = null;
                    runnable.run();
                    break;
                }
                break;
            case 3:
                h16Var.s();
                break;
            case 4:
                a16 a16Var = h16Var.m;
                if (a16Var != null) {
                    nm.x1(a16Var.getContentView());
                    break;
                }
                break;
            case 5:
                a16 a16Var2 = h16Var.m;
                if (a16Var2 != null) {
                    nm.x1(a16Var2.getContentView());
                    break;
                }
                break;
            case 6:
                a16 a16Var3 = h16Var.m;
                if (a16Var3 != null) {
                    nm.x1(a16Var3.getContentView());
                    break;
                }
                break;
            case 7:
                h16Var.s();
                break;
            case 8:
                h16Var.s();
                break;
            default:
                h16Var.v();
                break;
        }
    }
}
