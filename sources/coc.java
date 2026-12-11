// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class coc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qec b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ coc(qec qecVar, int i, long j) {
        this.b = qecVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qec qecVar = this.b;
        switch (b) {
            case 0:
                eoc eocVar = (eoc) qecVar.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) eocVar).a.s;
                nk R = lc3Var.R((b57) lc3Var.d.e);
                lc3Var.V(R, 1018, new hc3(R, i, j));
                break;
            default:
                eoc eocVar2 = (eoc) qecVar.c;
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) eocVar2).a.s;
                nk R2 = lc3Var2.R((b57) lc3Var2.d.e);
                lc3Var2.V(R2, 1021, new hc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ coc(qec qecVar, long j, int i) {
        this.b = qecVar;
        this.c = j;
        this.d = i;
    }
}
