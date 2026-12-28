// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ df2(lf2 lf2Var, long j, byte b) {
        this.a = b;
        this.b = lf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.n = j;
                lf2Var.r = true;
                lf2Var.l0();
                break;
            default:
                lf2Var.q0(j);
                break;
        }
    }
}
