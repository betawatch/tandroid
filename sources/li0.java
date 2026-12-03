// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class li0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni0 b;

    public /* synthetic */ li0(ni0 ni0Var, byte b) {
        this.a = b;
        this.b = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni0 ni0Var = this.b;
        switch (b) {
            case 0:
                ni0Var.a(null, false);
                break;
            default:
                ni0Var.b(true);
                break;
        }
    }
}
