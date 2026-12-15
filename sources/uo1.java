// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s06 b;

    public /* synthetic */ uo1(s06 s06Var, byte b) {
        this.a = b;
        this.b = s06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                s06Var.s();
                break;
            case 1:
                s06Var.s();
                break;
            case 2:
                s06Var.s();
                break;
            case 3:
                l06 l06Var = s06Var.m;
                if (l06Var != null) {
                    bm.w1(l06Var.getContentView());
                    break;
                }
                break;
            case 4:
                l06 l06Var2 = s06Var.m;
                if (l06Var2 != null) {
                    bm.w1(l06Var2.getContentView());
                    break;
                }
                break;
            case 5:
                l06 l06Var3 = s06Var.m;
                if (l06Var3 != null) {
                    bm.w1(l06Var3.getContentView());
                    break;
                }
                break;
            case 6:
                s06Var.s();
                break;
            case 7:
                s06Var.s();
                break;
            default:
                s06Var.v();
                break;
        }
    }
}
