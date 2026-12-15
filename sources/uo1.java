// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;

    public /* synthetic */ uo1(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.s();
                break;
            case 1:
                t06Var.s();
                break;
            case 2:
                t06Var.s();
                break;
            case 3:
                m06 m06Var = t06Var.m;
                if (m06Var != null) {
                    bm.w1(m06Var.getContentView());
                    break;
                }
                break;
            case 4:
                m06 m06Var2 = t06Var.m;
                if (m06Var2 != null) {
                    bm.w1(m06Var2.getContentView());
                    break;
                }
                break;
            case 5:
                m06 m06Var3 = t06Var.m;
                if (m06Var3 != null) {
                    bm.w1(m06Var3.getContentView());
                    break;
                }
                break;
            case 6:
                t06Var.s();
                break;
            case 7:
                t06Var.s();
                break;
            default:
                t06Var.v();
                break;
        }
    }
}
