// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class dqc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qgc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ dqc(qgc qgcVar, int i, long j) {
        this.b = qgcVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                fqc fqcVar = (fqc) qgcVar.c;
                String str = nmc.a;
                zc3 zc3Var = ((l94) fqcVar).a.s;
                ok R = zc3Var.R((z57) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                break;
            default:
                fqc fqcVar2 = (fqc) qgcVar.c;
                String str2 = nmc.a;
                zc3 zc3Var2 = ((l94) fqcVar2).a.s;
                ok R2 = zc3Var2.R((z57) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ dqc(qgc qgcVar, long j, int i) {
        this.b = qgcVar;
        this.c = j;
        this.d = i;
    }
}
