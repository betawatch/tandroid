// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b7b b;
    public final /* synthetic */ long c;

    public /* synthetic */ a7b(b7b b7bVar, long j, byte b) {
        this.a = b;
        this.b = b7bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b7b b7bVar = this.b;
        switch (b) {
            case 0:
                b7bVar.q.c0(b7bVar.b, b7bVar.c, this.c, true, true, b7bVar.n);
                break;
            default:
                b7bVar.q.c0(b7bVar.b, b7bVar.c, this.c, true, true, b7bVar.n);
                break;
        }
    }
}
