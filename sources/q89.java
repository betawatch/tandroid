// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v89 b;

    public /* synthetic */ q89(v89 v89Var, byte b) {
        this.a = b;
        this.b = v89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v89 v89Var = this.b;
        switch (b) {
            case 0:
                if (v89Var.h == null && v89Var.d != null && !v89Var.isFinished && v89Var.getParentActivity() != null) {
                    v89Var.h0(v89Var.d.H0(), 0.0f, true);
                    v89Var.h.setVisibility(4);
                    n14 n14Var = v89Var.y;
                    if (n14Var != null) {
                        n14Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                n14 n14Var2 = v89Var.y;
                if (n14Var2 != null) {
                    n14Var2.invalidate();
                }
                v89Var.o0();
                break;
            default:
                v89Var.m0();
                break;
        }
    }
}
