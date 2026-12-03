// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ al6(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new al6(xl3Var, (byte) 1));
                break;
            default:
                xl3Var.a("CANCELLED");
                break;
        }
    }
}
