// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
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
                u9f.c(kr0Var.currentAccount, j3);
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
