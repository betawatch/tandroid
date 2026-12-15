// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw5 b;
    public final /* synthetic */ z98 c;

    public /* synthetic */ iw5(kw5 kw5Var, z98 z98Var, byte b) {
        this.a = b;
        this.b = kw5Var;
        this.c = z98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z98 z98Var = this.c;
        kw5 kw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new iw5(kw5Var, z98Var, (byte) 1));
                break;
            default:
                kw5Var.i = z98Var.a;
                break;
        }
    }
}
