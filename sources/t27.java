// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c37 b;

    public /* synthetic */ t27(c37 c37Var, byte b) {
        this.a = b;
        this.b = c37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c37 c37Var = this.b;
        switch (b) {
            case 0:
                c37Var.e();
                break;
            case 1:
                c37.k(c37Var.q, true, true);
                break;
            default:
                c37Var.e();
                break;
        }
    }
}
