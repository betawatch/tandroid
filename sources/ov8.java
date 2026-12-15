// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv8 b;

    public /* synthetic */ ov8(tv8 tv8Var, byte b) {
        this.a = b;
        this.b = tv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tv8 tv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = tv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    break;
                }
                break;
            default:
                tv8Var.a();
                break;
        }
    }
}
