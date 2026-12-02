// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class alc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xhb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ alc(xhb xhbVar, int i, long j) {
        this.b = xhbVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                clc clcVar = (clc) xhbVar.c;
                String str = mhc.a;
                kb3 kb3Var = ((t74) clcVar).a.s;
                tj R = kb3Var.R((y27) kb3Var.d.e);
                kb3Var.V(R, 1018, new gb3(R, i, j));
                break;
            default:
                clc clcVar2 = (clc) xhbVar.c;
                String str2 = mhc.a;
                kb3 kb3Var2 = ((t74) clcVar2).a.s;
                tj R2 = kb3Var2.R((y27) kb3Var2.d.e);
                kb3Var2.V(R2, 1021, new gb3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ alc(xhb xhbVar, long j, int i) {
        this.b = xhbVar;
        this.c = j;
        this.d = i;
    }
}
