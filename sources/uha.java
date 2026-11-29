// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wha b;

    public /* synthetic */ uha(wha whaVar, byte b) {
        this.a = b;
        this.b = whaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        wha whaVar = this.b;
        switch (b) {
            case 0:
                whaVar.post(new uha(whaVar, b2));
                break;
            default:
                whaVar.c0.N0 = true;
                whaVar.I.clear();
                whaVar.J.clear();
                whaVar.K.clear();
                whaVar.invalidate();
                break;
        }
    }
}
