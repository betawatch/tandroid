// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c5e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ c5e(hh7 hh7Var, long j, String str, byte b) {
        this.a = b;
        this.b = hh7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        hh7 hh7Var = this.b;
        switch (b) {
            case 0:
                q28 f = q28.f(hh7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(q28.C1, hh7Var, valueOf, str, bool, bool);
                break;
            default:
                j5e.h(hh7Var, j, str);
                break;
        }
    }
}
