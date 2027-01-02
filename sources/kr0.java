// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kr0(long j, long j2, long j3, i82 i82Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = i82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                mr0 mr0Var = (mr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                mr0Var.c(j2, j3, j, true);
                xai.c(mr0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                b81.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                b81.p0 = valueOf;
                ((i82) obj).a(b81.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ kr0(mr0 mr0Var, long j, long j2, long j3) {
        this.e = mr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
