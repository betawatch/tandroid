// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ k8c(s87 s87Var, long j, String str, byte b) {
        this.a = b;
        this.b = s87Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                ds7 f = ds7.f(s87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(ds7.A1, s87Var, valueOf, str, bool, bool);
                break;
            default:
                r8c.h(s87Var, j, str);
                break;
        }
    }
}
