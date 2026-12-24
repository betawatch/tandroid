// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gr0(long j, long j2, long j3, ka2 ka2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ka2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                ir0 ir0Var = (ir0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                ir0Var.c(j2, j3, j, true);
                odf.c(ir0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                i81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                i81.m0 = valueOf;
                ((ka2) obj).a(i81.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ gr0(ir0 ir0Var, long j, long j2, long j3) {
        this.e = ir0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
