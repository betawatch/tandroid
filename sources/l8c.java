// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ l8c(t87 t87Var, long j, String str, byte b) {
        this.a = b;
        this.b = t87Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        t87 t87Var = this.b;
        switch (b) {
            case 0:
                es7 f = es7.f(t87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(es7.A1, t87Var, valueOf, str, bool, bool);
                break;
            default:
                s8c.h(t87Var, j, str);
                break;
        }
    }
}
