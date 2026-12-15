// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc6 b;

    public /* synthetic */ rc6(vc6 vc6Var, byte b) {
        this.a = b;
        this.b = vc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vc6 vc6Var = this.b;
        switch (b) {
            case 0:
                vc6Var.b();
                break;
            case 1:
                vc6Var.v(new k1d(), false);
                break;
            default:
                vc6Var.c();
                break;
        }
    }
}
