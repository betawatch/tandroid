// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
