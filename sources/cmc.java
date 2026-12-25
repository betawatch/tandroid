// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ cmc(qh7 qh7Var, long j, String str, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                v28 f = v28.f(qh7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(v28.C1, qh7Var, valueOf, str, bool, bool);
                break;
            default:
                jmc.h(qh7Var, j, str);
                break;
        }
    }
}
