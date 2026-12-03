// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class i40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj2 b;
    public final /* synthetic */ pb3 c;

    public /* synthetic */ i40(bj2 bj2Var, pb3 pb3Var, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = pb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bj2 bj2Var = this.b;
                pb3 pb3Var = this.c;
                synchronized (pb3Var) {
                }
                m40 m40Var = (m40) bj2Var.c;
                String str = hic.a;
                ec3 ec3Var = ((p84) m40Var).a.s;
                ck R = ec3Var.R((t37) ec3Var.d.e);
                ec3Var.V(R, 1013, new ac3(R, pb3Var, (byte) 15));
                break;
            default:
                bj2 bj2Var2 = this.b;
                pb3 pb3Var2 = this.c;
                m40 m40Var2 = (m40) bj2Var2.c;
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) m40Var2).a.s;
                ck U = ec3Var2.U();
                ec3Var2.V(U, 1007, new ac3(U, pb3Var2, (byte) 10));
                break;
        }
    }
}
