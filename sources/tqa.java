// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gta b;
    public final /* synthetic */ int c;

    public /* synthetic */ tqa(gta gtaVar, int i, byte b) {
        this.a = b;
        this.b = gtaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gta gtaVar = this.b;
        switch (b) {
            case 0:
                gtaVar.h.scrollBy(0, i);
                break;
            case 1:
                gtaVar.h.scrollBy(0, i);
                break;
            default:
                gtaVar.h.scrollBy(0, i);
                break;
        }
    }
}
