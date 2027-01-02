// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e9f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ e9f(n57 n57Var, long j, String str, byte b) {
        this.a = b;
        this.b = n57Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        n57 n57Var = this.b;
        switch (b) {
            case 0:
                jq7 f = jq7.f(n57Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(jq7.C1, n57Var, valueOf, str, bool, bool);
                break;
            default:
                l9f.h(n57Var, j, str);
                break;
        }
    }
}
