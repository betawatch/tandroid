// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lha b;

    public /* synthetic */ kha(lha lhaVar, byte b) {
        this.a = b;
        this.b = lhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lha lhaVar = this.b;
        switch (b) {
            case 0:
                if (lhaVar.x) {
                    lhaVar.d();
                    break;
                }
                break;
            default:
                lhaVar.invalidateSelf();
                break;
        }
    }
}
