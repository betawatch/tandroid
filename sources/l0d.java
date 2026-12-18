// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l0d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ iga b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ l0d(iga igaVar, int i, long j) {
        this.b = igaVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                n0d n0dVar = (n0d) igaVar.c;
                String str = ovc.a;
                je3 je3Var = ((pc4) n0dVar).a.s;
                pk R = je3Var.R((sb7) je3Var.d.e);
                je3Var.V(R, 1018, new fe3(R, i, j));
                break;
            default:
                n0d n0dVar2 = (n0d) igaVar.c;
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) n0dVar2).a.s;
                pk R2 = je3Var2.R((sb7) je3Var2.d.e);
                je3Var2.V(R2, 1021, new fe3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ l0d(iga igaVar, long j, int i) {
        this.b = igaVar;
        this.c = j;
        this.d = i;
    }
}
