// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
