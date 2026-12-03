// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m97 b;

    public /* synthetic */ l97(m97 m97Var, byte b) {
        this.a = b;
        this.b = m97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m97 m97Var = this.b;
        switch (b) {
            case 0:
                if (m97Var.W != -1) {
                    es7.f(m97Var.Y.d0.x).j(m97Var.W);
                    m97Var.W = -1;
                    break;
                }
                break;
            case 1:
                m97Var.Y.i();
                break;
            default:
                if (m97Var.W != -1) {
                    es7.f(m97Var.Y.d0.x).j(m97Var.W);
                    m97Var.W = -1;
                    break;
                }
                break;
        }
    }
}
