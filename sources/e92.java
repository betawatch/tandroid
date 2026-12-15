// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
