// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ex7(px7 px7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = px7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        px7 px7Var = this.b;
        switch (b) {
            case 0:
                px7Var.G = j2;
                px7Var.H = j;
                break;
            default:
                px7Var.i(j2, j);
                break;
        }
    }
}
