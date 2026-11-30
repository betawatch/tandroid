// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;
    public final /* synthetic */ ba3 c;

    public /* synthetic */ k30(uh2 uh2Var, ba3 ba3Var, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = ba3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uh2 uh2Var = this.b;
                ba3 ba3Var = this.c;
                synchronized (ba3Var) {
                }
                o30 o30Var = (o30) uh2Var.c;
                String str = egc.a;
                qa3 qa3Var = ((y64) o30Var).a.s;
                uj R = qa3Var.R((a27) qa3Var.d.e);
                qa3Var.V(R, 1013, new ma3(R, ba3Var, (byte) 15));
                break;
            default:
                uh2 uh2Var2 = this.b;
                ba3 ba3Var2 = this.c;
                o30 o30Var2 = (o30) uh2Var2.c;
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) o30Var2).a.s;
                uj U = qa3Var2.U();
                qa3Var2.V(U, 1007, new ma3(U, ba3Var2, (byte) 10));
                break;
        }
    }
}
