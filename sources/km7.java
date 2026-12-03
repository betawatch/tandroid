// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm7 b;

    public /* synthetic */ km7(rm7 rm7Var, byte b) {
        this.a = b;
        this.b = rm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rm7 rm7Var = this.b;
        switch (b) {
            case 0:
                rm7Var.dismiss();
                break;
            case 1:
                rm7Var.W0(true, false);
                break;
            default:
                rm7Var.W0(true, false);
                break;
        }
    }
}
