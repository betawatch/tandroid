// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s67 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ o5c(s67 s67Var, long j, String str, byte b) {
        this.a = b;
        this.b = s67Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        s67 s67Var = this.b;
        switch (b) {
            case 0:
                op7 f = op7.f(s67Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(op7.A1, s67Var, valueOf, str, bool, bool);
                break;
            default:
                v5c.g(s67Var, j, str);
                break;
        }
    }
}
