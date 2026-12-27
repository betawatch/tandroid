// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ o6e(vh7 vh7Var, long j, String str, byte b) {
        this.a = b;
        this.b = vh7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        vh7 vh7Var = this.b;
        switch (b) {
            case 0:
                e38 f = e38.f(vh7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(e38.C1, vh7Var, valueOf, str, bool, bool);
                break;
            default:
                v6e.h(vh7Var, j, str);
                break;
        }
    }
}
