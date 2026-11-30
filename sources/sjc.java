// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sjc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gbb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ sjc(gbb gbbVar, int i, long j) {
        this.b = gbbVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        gbb gbbVar = this.b;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) gbbVar.c;
                String str = egc.a;
                qa3 qa3Var = ((y64) ujcVar).a.s;
                uj R = qa3Var.R((a27) qa3Var.d.e);
                qa3Var.V(R, 1018, new ma3(R, i, j));
                break;
            default:
                ujc ujcVar2 = (ujc) gbbVar.c;
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) ujcVar2).a.s;
                uj R2 = qa3Var2.R((a27) qa3Var2.d.e);
                qa3Var2.V(R2, 1021, new ma3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ sjc(gbb gbbVar, long j, int i) {
        this.b = gbbVar;
        this.c = j;
        this.d = i;
    }
}
