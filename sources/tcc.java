// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ tcc(ab7 ab7Var, long j, String str, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                rv7 f = rv7.f(ab7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(rv7.C1, ab7Var, valueOf, str, bool, bool);
                break;
            default:
                adc.h(ab7Var, j, str);
                break;
        }
    }
}
