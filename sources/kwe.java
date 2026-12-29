// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kwe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wwe b;
    public final /* synthetic */ long c;

    public /* synthetic */ kwe(wwe wweVar, long j, byte b) {
        this.a = b;
        this.b = wweVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        wwe wweVar = this.b;
        switch (b) {
            case 0:
                wweVar.c.put(j, 0);
                wweVar.getNotificationCenter().k(ex7.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                wweVar.o(0, j, false);
                break;
        }
    }
}
