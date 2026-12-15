// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class op4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up4 b;

    public /* synthetic */ op4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                up4Var.t();
                if (up4Var.b.k()) {
                    bm.g3(this, 500L);
                    break;
                }
                break;
            default:
                if (!up4Var.b.U()) {
                    up4Var.x = false;
                    up4Var.q(false);
                    up4Var.z = false;
                    break;
                } else {
                    bm.g3(this, 1500L);
                    break;
                }
        }
    }
}
