// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj4 b;

    public /* synthetic */ oi4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                mj4Var.q0();
                break;
            default:
                mj4Var.p0();
                break;
        }
    }
}
