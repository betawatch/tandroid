// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi3 b;

    public /* synthetic */ sn6(bi3 bi3Var, byte b) {
        this.a = b;
        this.b = bi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi3 bi3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new sn6(bi3Var, (byte) 1));
                break;
            default:
                bi3Var.a("CANCELLED");
                break;
        }
    }
}
