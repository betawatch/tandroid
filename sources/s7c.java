// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ s7c(z77 z77Var, long j, String str, byte b) {
        this.a = b;
        this.b = z77Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        z77 z77Var = this.b;
        switch (b) {
            case 0:
                or7 f = or7.f(z77Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(or7.A1, z77Var, valueOf, str, bool, bool);
                break;
            default:
                z7c.h(z77Var, j, str);
                break;
        }
    }
}
