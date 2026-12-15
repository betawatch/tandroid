// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nu6(pu6 pu6Var, int i, byte b) {
        this.a = b;
        this.b = pu6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pu6 pu6Var = this.b;
        switch (b) {
            case 0:
                try {
                    pu6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    pu6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    pu6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            default:
                try {
                    pu6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
        }
    }
}
