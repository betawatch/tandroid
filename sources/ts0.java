// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ts0(long j, long j2, long j3, gc2 gc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = gc2Var;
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
                k5h.c(vs0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                w91.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                w91.p0 = valueOf;
                ((gc2) obj).a(w91.o0, valueOf);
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
