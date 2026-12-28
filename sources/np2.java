// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ np2(tp2 tp2Var, long j, byte b) {
        this.a = b;
        this.b = tp2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                tp2Var.i0(j);
                break;
            default:
                tp2Var.presentFragment(yv1.ra(j));
                break;
        }
    }
}
