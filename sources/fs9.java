// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs9 b;

    public /* synthetic */ fs9(hs9 hs9Var, byte b) {
        this.a = b;
        this.b = hs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.b;
        switch (b) {
            case 0:
                hs9Var.g(false);
                break;
            default:
                es7.f(hs9Var.c).k(es7.h5, new Object[0]);
                break;
        }
    }
}
