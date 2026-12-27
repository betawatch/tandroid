// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class v0e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1e b;
    public final /* synthetic */ long c;

    public /* synthetic */ v0e(h1e h1eVar, long j, byte b) {
        this.a = b;
        this.b = h1eVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h1e h1eVar = this.b;
        switch (b) {
            case 0:
                h1eVar.c.put(j, 0);
                h1eVar.getNotificationCenter().k(q28.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                h1eVar.o(0, j, false);
                break;
        }
    }
}
