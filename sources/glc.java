// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class glc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ glc(ug7 ug7Var, long j, String str, byte b) {
        this.a = b;
        this.b = ug7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        ug7 ug7Var = this.b;
        switch (b) {
            case 0:
                v18 f = v18.f(ug7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(v18.C1, ug7Var, valueOf, str, bool, bool);
                break;
            default:
                nlc.h(ug7Var, j, str);
                break;
        }
    }
}
