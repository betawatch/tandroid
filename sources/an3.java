// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn3 b;

    public /* synthetic */ an3(fn3 fn3Var, byte b) {
        this.a = b;
        this.b = fn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn3 fn3Var = this.b;
        switch (b) {
            case 0:
                fn3Var.X(false);
                break;
            default:
                fn3Var.O(true);
                break;
        }
    }
}
