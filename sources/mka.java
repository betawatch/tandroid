// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nka b;

    public /* synthetic */ mka(nka nkaVar, byte b) {
        this.a = b;
        this.b = nkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nka nkaVar = this.b;
        switch (b) {
            case 0:
                if (nkaVar.x) {
                    nkaVar.d();
                    break;
                }
                break;
            default:
                nkaVar.invalidateSelf();
                break;
        }
    }
}
