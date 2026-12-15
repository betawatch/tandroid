// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ sx9(fy9 fy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = fy9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fy9 fy9Var = this.b;
        switch (b) {
            case 0:
                fy9Var.h(exc);
                break;
            case 1:
                fy9Var.h(exc);
                break;
            case 2:
                fy9Var.h(exc);
                break;
            default:
                fy9Var.h(exc);
                break;
        }
    }
}
