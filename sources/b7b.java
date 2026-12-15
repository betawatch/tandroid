// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7b b;
    public final /* synthetic */ long c;

    public /* synthetic */ b7b(c7b c7bVar, long j, byte b) {
        this.a = b;
        this.b = c7bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c7b c7bVar = this.b;
        switch (b) {
            case 0:
                c7bVar.q.c0(c7bVar.b, c7bVar.c, this.c, true, true, c7bVar.n);
                break;
            default:
                c7bVar.q.c0(c7bVar.b, c7bVar.c, this.c, true, true, c7bVar.n);
                break;
        }
    }
}
