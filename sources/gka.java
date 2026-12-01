// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zma b;
    public final /* synthetic */ int c;

    public /* synthetic */ gka(zma zmaVar, int i, byte b) {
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
