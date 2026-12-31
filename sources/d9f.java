// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d9f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ d9f(z77 z77Var, long j, String str, byte b) {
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
                ws7 f = ws7.f(z77Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(ws7.C1, z77Var, valueOf, str, bool, bool);
                break;
            default:
                k9f.h(z77Var, j, str);
                break;
        }
    }
}
