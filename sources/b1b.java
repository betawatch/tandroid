// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1b b;
    public final /* synthetic */ long c;

    public /* synthetic */ b1b(c1b c1bVar, long j, byte b) {
        this.a = b;
        this.b = c1bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                c1bVar.q.c0(c1bVar.b, c1bVar.c, this.c, true, true, c1bVar.n);
                break;
            default:
                c1bVar.q.c0(c1bVar.b, c1bVar.c, this.c, true, true, c1bVar.n);
                break;
        }
    }
}
