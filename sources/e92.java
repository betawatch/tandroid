// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax3 b;

    public /* synthetic */ e92(ax3 ax3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                zw3 zw3Var = ax3Var.d;
                zw3Var.requestFocus();
                bm.H3(zw3Var);
                break;
            default:
                bm.w1(ax3Var.d);
                break;
        }
    }
}
