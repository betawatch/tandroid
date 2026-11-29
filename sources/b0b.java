// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0b b;
    public final /* synthetic */ long c;

    public /* synthetic */ b0b(c0b c0bVar, long j, byte b) {
        this.a = b;
        this.b = c0bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c0b c0bVar = this.b;
        switch (b) {
            case 0:
                c0bVar.q.c0(c0bVar.b, c0bVar.c, this.c, true, true, c0bVar.n);
                break;
            default:
                c0bVar.q.c0(c0bVar.b, c0bVar.c, this.c, true, true, c0bVar.n);
                break;
        }
    }
}
