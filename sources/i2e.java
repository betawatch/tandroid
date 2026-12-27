// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class i2e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2e b;
    public final /* synthetic */ long c;

    public /* synthetic */ i2e(u2e u2eVar, long j, byte b) {
        this.a = b;
        this.b = u2eVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        u2e u2eVar = this.b;
        switch (b) {
            case 0:
                u2eVar.c.put(j, 0);
                u2eVar.getNotificationCenter().k(e38.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                u2eVar.o(0, j, false);
                break;
        }
    }
}
