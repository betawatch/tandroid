// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ l8c(u87 u87Var, long j, String str, byte b) {
        this.a = b;
        this.b = u87Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        u87 u87Var = this.b;
        switch (b) {
            case 0:
                es7 f = es7.f(u87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(es7.A1, u87Var, valueOf, str, bool, bool);
                break;
            default:
                s8c.h(u87Var, j, str);
                break;
        }
    }
}
