// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt9 b;

    public /* synthetic */ gt9(jt9 jt9Var, byte b) {
        this.a = b;
        this.b = jt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt9 jt9Var = this.b;
        switch (b) {
            case 0:
                if (jt9Var.W != 0) {
                    jt9Var.V = true;
                    break;
                }
                break;
            default:
                jt9Var.c();
                break;
        }
    }
}
