// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br3 b;

    public /* synthetic */ sq3(br3 br3Var, byte b) {
        this.a = b;
        this.b = br3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        br3 br3Var = this.b;
        switch (b) {
            case 0:
                br3Var.h = true;
                br3Var.d(null);
                break;
            case 1:
                br3Var.d(null);
                break;
            case 2:
                br3Var.d(null);
                break;
            default:
                br3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
