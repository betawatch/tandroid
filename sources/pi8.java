// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti8 b;

    public /* synthetic */ pi8(ti8 ti8Var, byte b) {
        this.a = b;
        this.b = ti8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti8 ti8Var = this.b;
        switch (b) {
            case 0:
                ti8Var.d();
                break;
            default:
                ti8Var.f();
                break;
        }
    }
}
