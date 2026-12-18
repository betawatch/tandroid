// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ long c;

    public /* synthetic */ rf(yvc yvcVar, long j, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(Long.valueOf(j));
                break;
            default:
                yvcVar.a(Long.valueOf(j));
                break;
        }
    }
}
