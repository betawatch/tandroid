// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh2 b;

    public /* synthetic */ tg2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                sh2Var.u0();
                break;
            default:
                sh2Var.getMessagesController().e3(0, sh2Var.N, true);
                break;
        }
    }
}
