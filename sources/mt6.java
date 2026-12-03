// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ mt6(iw6 iw6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = j;
        this.d = j2;
        this.e = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.e;
        long j = this.d;
        long j2 = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            case 1:
                iw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            default:
                iw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
        }
    }
}
