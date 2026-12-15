// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class to9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo9 b;

    public /* synthetic */ to9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                yr9 yr9Var = zo9Var.M2;
                if (yr9Var != null && zo9Var.g2 != null) {
                    zo9Var.N2 = true;
                    yr9Var.b().a.n(false);
                    try {
                        zo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((lq9) zo9Var.g2).a(zo9Var, zo9Var.M2, true);
                    break;
                }
                break;
            case 1:
                zo9Var.L();
                break;
            default:
                zo9Var.Q();
                break;
        }
    }
}
