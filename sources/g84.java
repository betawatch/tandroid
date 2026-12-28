// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g84 extends i84 {
    public final lc1 c;
    public final /* synthetic */ k84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g84(k84 k84Var, long j, lc1 lc1Var) {
        super(j);
        this.d = k84Var;
        this.c = lc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // i84
    public final String toString() {
        return super.toString() + this.c;
    }
}
