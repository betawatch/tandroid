// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uza b;
    public final /* synthetic */ long c;

    public /* synthetic */ tza(uza uzaVar, long j, byte b) {
        this.a = b;
        this.b = uzaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uza uzaVar = this.b;
        switch (b) {
            case 0:
                uzaVar.q.c0(uzaVar.b, uzaVar.c, this.c, true, true, uzaVar.n);
                break;
            default:
                uzaVar.q.c0(uzaVar.b, uzaVar.c, this.c, true, true, uzaVar.n);
                break;
        }
    }
}
