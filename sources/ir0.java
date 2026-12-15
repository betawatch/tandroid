// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ir0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ir0(long j, long j2, long j3, la2 la2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = la2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                kr0 kr0Var = (kr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                kr0Var.c(j2, j3, j, true);
                eaf.c(kr0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                l81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                l81.m0 = valueOf;
                ((la2) obj).a(l81.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ ir0(kr0 kr0Var, long j, long j2, long j3) {
        this.e = kr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
