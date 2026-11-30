// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fvc b;

    public /* synthetic */ cvc(fvc fvcVar, byte b) {
        this.a = b;
        this.b = fvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fvc fvcVar = this.b;
        switch (b) {
            case 0:
                fvcVar.performClick();
                break;
            default:
                fvcVar.h.invalidate();
                fvcVar.n.invalidate();
                fvcVar.e.invalidate();
                break;
        }
    }
}
