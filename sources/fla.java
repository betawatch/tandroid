// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ fla(uoa uoaVar, boolean z, byte b) {
        this.a = b;
        this.b = uoaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uoaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    uoaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
