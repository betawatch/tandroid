// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro0 b;

    public /* synthetic */ co0(ro0 ro0Var, byte b) {
        this.a = b;
        this.b = ro0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ro0 ro0Var = this.b;
        switch (b) {
            case 0:
                ro0Var.a(null);
                break;
            default:
                pl.e3(new co0(ro0Var, (byte) 0));
                break;
        }
    }
}
