// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub2 b;

    public /* synthetic */ hb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                ub2Var.d0 = true;
                ub2Var.i0();
                break;
            case 1:
                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(ub2Var.a0));
                ub2Var.f0();
                break;
            case 2:
                ub2Var.h0(false);
                break;
            case 3:
                ub2Var.d0 = true;
                if (ub2Var.b.length() > 0) {
                    ub2Var.d0(ub2Var.b.getText().toString());
                }
                ub2Var.i0();
                break;
            case 4:
                ub2Var.f0();
                break;
            default:
                ub2Var.h0(true);
                break;
        }
    }
}
