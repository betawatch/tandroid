// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kq0(long j, long j2, long j3, o92 o92Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = o92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                mq0 mq0Var = (mq0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                mq0Var.c(j2, j3, j, true);
                r4f.c(mq0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                l71.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                l71.m0 = valueOf;
                ((o92) obj).a(l71.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ kq0(mq0 mq0Var, long j, long j2, long j3) {
        this.e = mq0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
