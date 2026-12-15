// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ tv6(py6 py6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = py6Var;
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
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                py6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            case 1:
                py6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            default:
                py6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
        }
    }
}
