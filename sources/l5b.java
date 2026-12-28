// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class l5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5b b;
    public final /* synthetic */ long c;

    public /* synthetic */ l5b(m5b m5bVar, long j, byte b) {
        this.a = b;
        this.b = m5bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m5b m5bVar = this.b;
        switch (b) {
            case 0:
                m5bVar.q.c0(m5bVar.b, m5bVar.c, this.c, true, true, m5bVar.n);
                break;
            default:
                m5bVar.q.c0(m5bVar.b, m5bVar.c, this.c, true, true, m5bVar.n);
                break;
        }
    }
}
