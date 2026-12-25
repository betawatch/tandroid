// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gic b;
    public final /* synthetic */ long c;

    public /* synthetic */ uhc(gic gicVar, long j, byte b) {
        this.a = b;
        this.b = gicVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gic gicVar = this.b;
        switch (b) {
            case 0:
                gicVar.c.put(j, 0);
                gicVar.getNotificationCenter().k(v28.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                gicVar.o(0, j, false);
                break;
        }
    }
}
