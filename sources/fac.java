// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k97 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ fac(k97 k97Var, long j, String str, byte b) {
        this.a = b;
        this.b = k97Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        k97 k97Var = this.b;
        switch (b) {
            case 0:
                yt7 f = yt7.f(k97Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(yt7.C1, k97Var, valueOf, str, bool, bool);
                break;
            default:
                mac.h(k97Var, j, str);
                break;
        }
    }
}
