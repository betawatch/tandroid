// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly4 b;

    public /* synthetic */ iy4(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                ly4Var.dismiss();
                break;
            default:
                ly4Var.z0();
                break;
        }
    }
}
