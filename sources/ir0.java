// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ir0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ir0(long j, long j2, long j3, ia2 ia2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ia2Var;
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
                a8f.c(kr0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                i81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                i81.m0 = valueOf;
                ((ia2) obj).a(i81.l0, valueOf);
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
