// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;
    public final /* synthetic */ ey c;

    public /* synthetic */ k28(m28 m28Var, ey eyVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = eyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey eyVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.p(eyVar, true);
                break;
            default:
                m28Var.f.f(new k28(m28Var, eyVar, (byte) 0));
                break;
        }
    }
}
