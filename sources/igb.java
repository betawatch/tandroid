// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class igb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ igb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                break;
            default:
                ohbVar.T();
                break;
        }
    }
}
