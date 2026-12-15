// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l31 b;

    public /* synthetic */ f41(l31 l31Var, byte b) {
        this.a = b;
        this.b = l31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l31 l31Var = this.b;
        switch (b) {
            case 0:
                l31Var.performHapticFeedback(3, 2);
                break;
            default:
                l31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
