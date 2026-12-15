// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fqc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sgc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ fqc(sgc sgcVar, int i, long j) {
        this.b = sgcVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        sgc sgcVar = this.b;
        switch (b) {
            case 0:
                hqc hqcVar = (hqc) sgcVar.c;
                String str = pmc.a;
                zc3 zc3Var = ((m94) hqcVar).a.s;
                ok R = zc3Var.R((a67) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                break;
            default:
                hqc hqcVar2 = (hqc) sgcVar.c;
                String str2 = pmc.a;
                zc3 zc3Var2 = ((m94) hqcVar2).a.s;
                ok R2 = zc3Var2.R((a67) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ fqc(sgc sgcVar, long j, int i) {
        this.b = sgcVar;
        this.c = j;
        this.d = i;
    }
}
