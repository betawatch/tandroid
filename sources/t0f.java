// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ t0f(dc7 dc7Var, long j, String str, byte b) {
        this.a = b;
        this.b = dc7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                ex7 f = ex7.f(dc7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(ex7.C1, dc7Var, valueOf, str, bool, bool);
                break;
            default:
                a1f.h(dc7Var, j, str);
                break;
        }
    }
}
