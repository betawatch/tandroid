// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2b b;
    public final /* synthetic */ long c;

    public /* synthetic */ g2b(h2b h2bVar, long j, byte b) {
        this.a = b;
        this.b = h2bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h2b h2bVar = this.b;
        switch (b) {
            case 0:
                h2bVar.q.c0(h2bVar.b, h2bVar.c, this.c, true, true, h2bVar.n);
                break;
            default:
                h2bVar.q.c0(h2bVar.b, h2bVar.c, this.c, true, true, h2bVar.n);
                break;
        }
    }
}
