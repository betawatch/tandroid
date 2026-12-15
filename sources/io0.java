// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo0 b;

    public /* synthetic */ io0(mo0 mo0Var, byte b) {
        this.a = b;
        this.b = mo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo0 mo0Var = this.b;
        switch (b) {
            case 0:
                mo0Var.dismiss();
                break;
            default:
                mo0Var.onBackPressed();
                break;
        }
    }
}
