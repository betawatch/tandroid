// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gbb b;
    public final /* synthetic */ ba3 c;

    public /* synthetic */ tjc(gbb gbbVar, ba3 ba3Var, byte b) {
        this.a = b;
        this.b = gbbVar;
        this.c = ba3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gbb gbbVar = this.b;
                ba3 ba3Var = this.c;
                ujc ujcVar = (ujc) gbbVar.c;
                String str = egc.a;
                qa3 qa3Var = ((y64) ujcVar).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1015, new ma3(U, ba3Var, (byte) 24));
                break;
            default:
                gbb gbbVar2 = this.b;
                ba3 ba3Var2 = this.c;
                synchronized (ba3Var2) {
                }
                ujc ujcVar2 = (ujc) gbbVar2.c;
                String str2 = egc.a;
                d74 d74Var = ((y64) ujcVar2).a;
                qa3 qa3Var2 = d74Var.s;
                uj R = qa3Var2.R((a27) qa3Var2.d.e);
                qa3Var2.V(R, 1020, new hu2(R, ba3Var2, (byte) 16));
                d74Var.S = null;
                break;
        }
    }
}
