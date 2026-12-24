// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class gbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sbc b;
    public final /* synthetic */ long c;

    public /* synthetic */ gbc(sbc sbcVar, long j, byte b) {
        this.a = b;
        this.b = sbcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sbc sbcVar = this.b;
        switch (b) {
            case 0:
                sbcVar.c.put(j, 0);
                sbcVar.getNotificationCenter().k(xw7.y5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                sbcVar.o(0, j, false);
                break;
        }
    }
}
