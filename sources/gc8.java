// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc8 b;

    public /* synthetic */ gc8(rc8 rc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                if (rc8Var.H) {
                    rc8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                rc8Var.h();
                break;
            default:
                int i = rc8.r0;
                rc8Var.h();
                break;
        }
    }
}
