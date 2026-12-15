// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl7 b;

    public /* synthetic */ pf(rl7 rl7Var, byte b) {
        this.a = b;
        this.b = rl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rl7 rl7Var = this.b;
        switch (b) {
            case 0:
                rl7Var.n(false);
                break;
            case 1:
                rl7Var.n(false);
                break;
            default:
                rl7Var.n(true);
                break;
        }
    }
}
