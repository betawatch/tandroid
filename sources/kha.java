// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
