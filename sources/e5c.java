// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y57 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ e5c(y57 y57Var, long j, String str, byte b) {
        this.a = b;
        this.b = y57Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        y57 y57Var = this.b;
        switch (b) {
            case 0:
                ep7 f = ep7.f(y57Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(ep7.A1, y57Var, valueOf, str, bool, bool);
                break;
            default:
                l5c.g(y57Var, j, str);
                break;
        }
    }
}
