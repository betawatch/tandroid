// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp7 b;

    public /* synthetic */ uo7(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                bp7Var.dismiss();
                break;
            case 1:
                bp7Var.W0(true, false);
                break;
            default:
                bp7Var.W0(true, false);
                break;
        }
    }
}
