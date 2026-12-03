// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ cf(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.i(false);
                break;
            case 1:
                gj7Var.i(false);
                break;
            default:
                gj7Var.i(true);
                break;
        }
    }
}
