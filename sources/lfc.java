// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ lfc(fc7 fc7Var, long j, String str, byte b) {
        this.a = b;
        this.b = fc7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        fc7 fc7Var = this.b;
        switch (b) {
            case 0:
                xw7 f = xw7.f(fc7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(xw7.C1, fc7Var, valueOf, str, bool, bool);
                break;
            default:
                tfc.h(fc7Var, j, str);
                break;
        }
    }
}
