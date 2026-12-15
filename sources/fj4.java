// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj4 b;

    public /* synthetic */ fj4(hj4 hj4Var, byte b) {
        this.a = b;
        this.b = hj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hj4 hj4Var = this.b;
        switch (b) {
            case 0:
                hj4Var.d();
                break;
            case 1:
                hj4Var.a();
                break;
            default:
                hj4Var.b(hj4Var.E);
                break;
        }
    }
}
