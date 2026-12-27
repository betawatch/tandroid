// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ts0(long j, long j2, long j3, hc2 hc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = hc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                vs0 vs0Var = (vs0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                vs0Var.c(j2, j3, j, true);
                y6h.c(vs0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                x91.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                x91.p0 = valueOf;
                ((hc2) obj).a(x91.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ ts0(vs0 vs0Var, long j, long j2, long j3) {
        this.e = vs0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
