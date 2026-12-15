// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class u53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a53 b;
    public final /* synthetic */ oz4 c;

    public /* synthetic */ u53(a53 a53Var, oz4 oz4Var, byte b) {
        this.a = b;
        this.b = a53Var;
        this.c = oz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a53 a53Var = this.b;
        switch (b) {
            case 0:
                a53Var.M(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new nz4("No provider data returned", (byte) 2);
                }
                a53Var.M(obj);
                break;
            default:
                a53Var.M(obj);
                break;
        }
    }
}
