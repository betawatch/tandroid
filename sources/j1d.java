// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class j1d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ t7b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ j1d(t7b t7bVar, int i, long j) {
        this.b = t7bVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        t7b t7bVar = this.b;
        switch (b) {
            case 0:
                m1d m1dVar = (m1d) t7bVar.c;
                String str = swc.a;
                lf3 lf3Var = ((sd4) m1dVar).a.s;
                pl R = lf3Var.R((qc7) lf3Var.d.e);
                lf3Var.V(R, 1018, new hf3(R, i, j));
                break;
            default:
                m1d m1dVar2 = (m1d) t7bVar.c;
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) m1dVar2).a.s;
                pl R2 = lf3Var2.R((qc7) lf3Var2.d.e);
                lf3Var2.V(R2, 1021, new hf3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ j1d(t7b t7bVar, long j, int i) {
        this.b = t7bVar;
        this.c = j;
        this.d = i;
    }
}
