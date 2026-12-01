// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
