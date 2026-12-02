// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ika implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zma b;
    public final /* synthetic */ int c;

    public /* synthetic */ ika(zma zmaVar, int i, byte b) {
        this.a = b;
        this.b = zmaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zma zmaVar = this.b;
        switch (b) {
            case 0:
                zmaVar.h.scrollBy(0, i);
                break;
            case 1:
                zmaVar.h.scrollBy(0, i);
                break;
            default:
                zmaVar.h.scrollBy(0, i);
                break;
        }
    }
}
