// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7b b;
    public final /* synthetic */ long c;

    public /* synthetic */ d7b(e7b e7bVar, long j, byte b) {
        this.a = b;
        this.b = e7bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                e7bVar.q.c0(e7bVar.b, e7bVar.c, this.c, true, true, e7bVar.n);
                break;
            default:
                e7bVar.q.c0(e7bVar.b, e7bVar.c, this.c, true, true, e7bVar.n);
                break;
        }
    }
}
