// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ long c;

    public /* synthetic */ cf(qic qicVar, long j, byte b) {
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
