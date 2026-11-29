// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uka b;
    public final /* synthetic */ int c;

    public /* synthetic */ dia(uka ukaVar, int i, byte b) {
        this.a = b;
        this.b = ukaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uka ukaVar = this.b;
        switch (b) {
            case 0:
                ukaVar.h.scrollBy(0, i);
                break;
            case 1:
                ukaVar.h.scrollBy(0, i);
                break;
            default:
                ukaVar.h.scrollBy(0, i);
                break;
        }
    }
}
