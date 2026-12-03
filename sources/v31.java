// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b31 b;

    public /* synthetic */ v31(b31 b31Var, byte b) {
        this.a = b;
        this.b = b31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b31 b31Var = this.b;
        switch (b) {
            case 0:
                b31Var.performHapticFeedback(3, 2);
                break;
            default:
                b31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
