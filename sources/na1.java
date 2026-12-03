// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa1 b;

    public /* synthetic */ na1(pa1 pa1Var, byte b) {
        this.a = b;
        this.b = pa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa1 pa1Var = this.b;
        switch (b) {
            case 0:
                pa1Var.x = false;
                pa1Var.c();
                break;
            default:
                pa1Var.a.setVisibility(4);
                break;
        }
    }
}
