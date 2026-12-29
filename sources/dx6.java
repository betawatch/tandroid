// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class dx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ dx6(zz6 zz6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = zz6Var;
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
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            case 1:
                zz6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            default:
                zz6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
        }
    }
}
