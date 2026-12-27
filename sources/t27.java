// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class t27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ t27(q57 q57Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = q57Var;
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
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            case 1:
                q57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            default:
                q57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
        }
    }
}
