// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g36 b;
    public final /* synthetic */ tad c;
    public final /* synthetic */ long d;

    public /* synthetic */ b36(g36 g36Var, tad tadVar, long j, byte b) {
        this.a = b;
        this.b = g36Var;
        this.c = tadVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tad tadVar = this.c;
        g36 g36Var = this.b;
        switch (b) {
            case 0:
                gj7.w1(g36Var.a).q4(tadVar.users, false);
                xr0.b(g36Var.a).c(this.d, tadVar.bot_id, tadVar.query_id, false);
                break;
            default:
                gj7.w1(g36Var.a).q4(tadVar.users, false);
                xr0.b(g36Var.a).c(this.d, tadVar.bot_id, tadVar.query_id, false);
                break;
        }
    }
}
