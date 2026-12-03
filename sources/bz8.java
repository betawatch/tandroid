// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz8 b;

    public /* synthetic */ bz8(lz8 lz8Var, byte b) {
        this.a = b;
        this.b = lz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                lz8Var.c();
                break;
            case 1:
                lz8Var.d();
                break;
            case 2:
                lz8Var.g(false);
                break;
            default:
                lz8Var.e();
                break;
        }
    }
}
