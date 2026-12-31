// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class g5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5f b;
    public final /* synthetic */ long c;

    public /* synthetic */ g5f(r5f r5fVar, long j, byte b) {
        this.a = b;
        this.b = r5fVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        r5f r5fVar = this.b;
        switch (b) {
            case 0:
                r5fVar.c.put(j, 0);
                r5fVar.getNotificationCenter().k(ws7.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                r5fVar.o(0, j, false);
                break;
        }
    }
}
