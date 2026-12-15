// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh5 b;

    public /* synthetic */ ih5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                int width = jh5Var.getWidth();
                int height = jh5Var.getHeight();
                if (jh5Var.w && !jh5Var.y && width > 0 && height > 0 && !jh5Var.a.isEmpty() && jh5Var.F > 0.0f && jh5Var.b() && Math.abs(Math.log((width / height) / jh5Var.F)) > 0.06d) {
                    jh5Var.f(true);
                    break;
                }
                break;
            default:
                if (jh5Var.y) {
                    jh5Var.g();
                    jh5Var.post(new ih5(jh5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
