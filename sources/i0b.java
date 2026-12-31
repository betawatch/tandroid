// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class i0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j0b b;
    public final /* synthetic */ long c;

    public /* synthetic */ i0b(j0b j0bVar, long j, byte b) {
        this.a = b;
        this.b = j0bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j0b j0bVar = this.b;
        switch (b) {
            case 0:
                j0bVar.q.c0(j0bVar.b, j0bVar.c, this.c, true, true, j0bVar.n);
                break;
            default:
                j0bVar.q.c0(j0bVar.b, j0bVar.c, this.c, true, true, j0bVar.n);
                break;
        }
    }
}
