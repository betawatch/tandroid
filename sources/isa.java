// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class isa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ psa b;

    public /* synthetic */ isa(psa psaVar, byte b) {
        this.a = b;
        this.b = psaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        psa psaVar = this.b;
        switch (b) {
            case 0:
                psaVar.F();
                break;
            default:
                psaVar.X();
                break;
        }
    }
}
