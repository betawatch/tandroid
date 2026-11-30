// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a77 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ l6c(a77 a77Var, long j, String str, byte b) {
        this.a = b;
        this.b = a77Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        a77 a77Var = this.b;
        switch (b) {
            case 0:
                lq7 f = lq7.f(a77Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(lq7.A1, a77Var, valueOf, str, bool, bool);
                break;
            default:
                s6c.h(a77Var, j, str);
                break;
        }
    }
}
