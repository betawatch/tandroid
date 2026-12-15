// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q06 b;

    public /* synthetic */ uo1(q06 q06Var, byte b) {
        this.a = b;
        this.b = q06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06Var.s();
                break;
            case 1:
                q06Var.s();
                break;
            case 2:
                q06Var.s();
                break;
            case 3:
                j06 j06Var = q06Var.m;
                if (j06Var != null) {
                    bm.w1(j06Var.getContentView());
                    break;
                }
                break;
            case 4:
                j06 j06Var2 = q06Var.m;
                if (j06Var2 != null) {
                    bm.w1(j06Var2.getContentView());
                    break;
                }
                break;
            case 5:
                j06 j06Var3 = q06Var.m;
                if (j06Var3 != null) {
                    bm.w1(j06Var3.getContentView());
                    break;
                }
                break;
            case 6:
                q06Var.s();
                break;
            case 7:
                q06Var.s();
                break;
            default:
                q06Var.v();
                break;
        }
    }
}
