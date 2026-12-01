// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ q7c(a87 a87Var, long j, String str, byte b) {
        this.a = b;
        this.b = a87Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        a87 a87Var = this.b;
        switch (b) {
            case 0:
                nr7 f = nr7.f(a87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(nr7.A1, a87Var, valueOf, str, bool, bool);
                break;
            default:
                x7c.h(a87Var, j, str);
                break;
        }
    }
}
