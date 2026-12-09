// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vzc b;

    public /* synthetic */ rzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.performClick();
                break;
            default:
                vzcVar.h.invalidate();
                vzcVar.n.invalidate();
                vzcVar.e.invalidate();
                break;
        }
    }
}
