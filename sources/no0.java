// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp0 b;

    public /* synthetic */ no0(cp0 cp0Var, byte b) {
        this.a = b;
        this.b = cp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp0 cp0Var = this.b;
        switch (b) {
            case 0:
                cp0Var.a(null);
                break;
            default:
                bm.f3(new no0(cp0Var, (byte) 0));
                break;
        }
    }
}
