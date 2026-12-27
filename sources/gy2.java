// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy2 b;

    public /* synthetic */ gy2(sy2 sy2Var, byte b) {
        this.a = b;
        this.b = sy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy2 sy2Var = this.b;
        switch (b) {
            case 0:
                sy2Var.m0();
                break;
            case 1:
                if (sy2Var.N) {
                    sy2Var.d.d.requestFocus();
                    an.J3(sy2Var.d.d);
                    break;
                }
                break;
            default:
                sy2Var.presentFragment(qx1.ra(sy2Var.L), true);
                break;
        }
    }
}
