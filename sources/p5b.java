// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5b b;
    public final /* synthetic */ long c;

    public /* synthetic */ p5b(q5b q5bVar, long j, byte b) {
        this.a = b;
        this.b = q5bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.q.c0(q5bVar.b, q5bVar.c, this.c, true, true, q5bVar.n);
                break;
            default:
                q5bVar.q.c0(q5bVar.b, q5bVar.c, this.c, true, true, q5bVar.n);
                break;
        }
    }
}
