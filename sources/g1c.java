// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class g1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1c b;
    public final /* synthetic */ long c;

    public /* synthetic */ g1c(s1c s1cVar, long j, byte b) {
        this.a = b;
        this.b = s1cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s1c s1cVar = this.b;
        switch (b) {
            case 0:
                s1cVar.c.put(j, 0);
                s1cVar.getNotificationCenter().k(op7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                s1cVar.n(0, j, false);
                break;
        }
    }
}
