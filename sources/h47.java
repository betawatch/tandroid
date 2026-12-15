// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class h47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x47 b;

    public /* synthetic */ h47(x47 x47Var, byte b) {
        this.a = b;
        this.b = x47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                x47Var.m0(new h47(x47Var, (byte) 1));
                break;
            default:
                x47Var.p0();
                break;
        }
    }
}
