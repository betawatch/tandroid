// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa1 b;

    public /* synthetic */ aa1(wa1 wa1Var, byte b) {
        this.a = b;
        this.b = wa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wa1 wa1Var = this.b;
        switch (b) {
            case 0:
                wa1Var.m0(false);
                break;
            default:
                wa1Var.d0();
                break;
        }
    }
}
