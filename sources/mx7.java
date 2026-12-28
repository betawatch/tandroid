// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class mx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ mx7(xx7 xx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = xx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        xx7 xx7Var = this.b;
        switch (b) {
            case 0:
                xx7Var.J = j2;
                xx7Var.K = j;
                break;
            default:
                xx7Var.i(j2, j);
                break;
        }
    }
}
