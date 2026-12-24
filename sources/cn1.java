// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ cn1(zv1 zv1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.T9(j2, j);
                break;
            default:
                zv1Var.r9(j2, j);
                break;
        }
    }
}
