// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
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
