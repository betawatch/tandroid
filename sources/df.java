// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ long c;

    public /* synthetic */ df(qic qicVar, long j, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(Long.valueOf(j));
                break;
            default:
                qicVar.a(Long.valueOf(j));
                break;
        }
    }
}
