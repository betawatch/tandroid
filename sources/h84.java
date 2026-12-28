// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h84 extends i84 {
    public final tne c;

    public h84(long j, tne tneVar) {
        super(j);
        this.c = tneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // i84
    public final String toString() {
        return super.toString() + this.c;
    }
}
