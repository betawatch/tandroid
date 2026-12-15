// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed4 b;

    public /* synthetic */ sc4(ed4 ed4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                ed4Var.C();
                break;
            default:
                ed4Var.requestLayout();
                break;
        }
    }
}
