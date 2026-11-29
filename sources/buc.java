// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class buc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ euc b;

    public /* synthetic */ buc(euc eucVar, byte b) {
        this.a = b;
        this.b = eucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        euc eucVar = this.b;
        switch (b) {
            case 0:
                eucVar.performClick();
                break;
            default:
                eucVar.h.invalidate();
                eucVar.n.invalidate();
                eucVar.e.invalidate();
                break;
        }
    }
}
