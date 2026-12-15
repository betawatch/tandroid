// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v06 b;

    public /* synthetic */ uo1(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                v06Var.s();
                break;
            case 1:
                v06Var.s();
                break;
            case 2:
                v06Var.s();
                break;
            case 3:
                o06 o06Var = v06Var.m;
                if (o06Var != null) {
                    bm.w1(o06Var.getContentView());
                    break;
                }
                break;
            case 4:
                o06 o06Var2 = v06Var.m;
                if (o06Var2 != null) {
                    bm.w1(o06Var2.getContentView());
                    break;
                }
                break;
            case 5:
                o06 o06Var3 = v06Var.m;
                if (o06Var3 != null) {
                    bm.w1(o06Var3.getContentView());
                    break;
                }
                break;
            case 6:
                v06Var.s();
                break;
            case 7:
                v06Var.s();
                break;
            default:
                v06Var.v();
                break;
        }
    }
}
