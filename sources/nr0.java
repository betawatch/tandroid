// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nr0(long j, long j2, long j3, z82 z82Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = z82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                pr0 pr0Var = (pr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                pr0Var.c(j2, j3, j, true);
                i9i.c(pr0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                h81.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                h81.p0 = valueOf;
                ((z82) obj).a(h81.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ nr0(pr0 pr0Var, long j, long j2, long j3) {
        this.e = pr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
