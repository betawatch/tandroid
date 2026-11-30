// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;
    public final /* synthetic */ int c;

    public /* synthetic */ bja(tla tlaVar, int i, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.h.scrollBy(0, i);
                break;
            case 1:
                tlaVar.h.scrollBy(0, i);
                break;
            default:
                tlaVar.h.scrollBy(0, i);
                break;
        }
    }
}
