// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ tac(ca7 ca7Var, long j, String str, byte b) {
        this.a = b;
        this.b = ca7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        ca7 ca7Var = this.b;
        switch (b) {
            case 0:
                ru7 f = ru7.f(ca7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(ru7.C1, ca7Var, valueOf, str, bool, bool);
                break;
            default:
                abc.h(ca7Var, j, str);
                break;
        }
    }
}
