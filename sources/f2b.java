// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g2b b;
    public final /* synthetic */ long c;

    public /* synthetic */ f2b(g2b g2bVar, long j, byte b) {
        this.a = b;
        this.b = g2bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g2b g2bVar = this.b;
        switch (b) {
            case 0:
                g2bVar.q.c0(g2bVar.b, g2bVar.c, this.c, true, true, g2bVar.n);
                break;
            default:
                g2bVar.q.c0(g2bVar.b, g2bVar.c, this.c, true, true, g2bVar.n);
                break;
        }
    }
}
