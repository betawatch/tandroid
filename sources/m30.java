// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;
    public final /* synthetic */ sh5 c;

    public /* synthetic */ m30(uh2 uh2Var, sh5 sh5Var, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = sh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sh5 sh5Var = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                o30 o30Var = (o30) uh2Var.c;
                String str = egc.a;
                qa3 qa3Var = ((y64) o30Var).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1032, new pa3(U, sh5Var, (byte) 7));
                break;
            default:
                o30 o30Var2 = (o30) uh2Var.c;
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) o30Var2).a.s;
                uj U2 = qa3Var2.U();
                qa3Var2.V(U2, 1031, new ma3(U2, sh5Var, (byte) 20));
                break;
        }
    }
}
