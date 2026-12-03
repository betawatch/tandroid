// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class h40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ h40(bj2 bj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        bj2 bj2Var = this.b;
        switch (b) {
            case 0:
                m40 m40Var = (m40) bj2Var.c;
                String str = hic.a;
                ec3 ec3Var = ((p84) m40Var).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1029, new ac3(U, exc, (byte) 5));
                break;
            default:
                m40 m40Var2 = (m40) bj2Var.c;
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) m40Var2).a.s;
                ck U2 = ec3Var2.U();
                ec3Var2.V(U2, 1014, new ac3(U2, exc, (byte) 27));
                break;
        }
    }
}
