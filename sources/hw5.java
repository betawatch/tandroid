// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw5 b;

    public /* synthetic */ hw5(kw5 kw5Var, byte b) {
        this.a = b;
        this.b = kw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kw5 kw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = kw5Var.A;
                if (e21Var != null) {
                    kw5Var.a.g(e21Var);
                    kw5Var.A = null;
                    break;
                }
                break;
            default:
                kw5Var.a(null, true, null);
                break;
        }
    }
}
