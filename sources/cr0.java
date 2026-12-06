// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cr0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cr0(long j, long j2, long j3, ga2 ga2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ga2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                er0 er0Var = (er0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                er0Var.c(j2, j3, j, true);
                n7f.c(er0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                d81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                d81.m0 = valueOf;
                ((ga2) obj).a(d81.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ cr0(er0 er0Var, long j, long j2, long j3) {
        this.e = er0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
