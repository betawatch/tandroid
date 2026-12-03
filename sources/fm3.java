// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km3 b;

    public /* synthetic */ fm3(km3 km3Var, byte b) {
        this.a = b;
        this.b = km3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        km3 km3Var = this.b;
        switch (b) {
            case 0:
                km3Var.X(false);
                break;
            default:
                km3Var.O(true);
                break;
        }
    }
}
