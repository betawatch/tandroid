// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class knc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ knc(fi7 fi7Var, long j, String str, byte b) {
        this.a = b;
        this.b = fi7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        fi7 fi7Var = this.b;
        switch (b) {
            case 0:
                j38 f = j38.f(fi7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(j38.C1, fi7Var, valueOf, str, bool, bool);
                break;
            default:
                rnc.h(fi7Var, j, str);
                break;
        }
    }
}
