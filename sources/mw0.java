// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw3 b;

    public /* synthetic */ mw0(xw3 xw3Var, byte b) {
        this.a = b;
        this.b = xw3Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        xw3 xw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(xw3Var);
                bm.g3((Runnable) obj, 80L);
                break;
            default:
                xw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
