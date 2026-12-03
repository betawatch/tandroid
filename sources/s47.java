// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b57 b;

    public /* synthetic */ s47(b57 b57Var, byte b) {
        this.a = b;
        this.b = b57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b57 b57Var = this.b;
        switch (b) {
            case 0:
                b57Var.e();
                break;
            case 1:
                b57.k(b57Var.q, true, true);
                break;
            default:
                b57Var.e();
                break;
        }
    }
}
