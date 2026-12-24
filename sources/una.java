// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class una implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vna b;

    public /* synthetic */ una(vna vnaVar, byte b) {
        this.a = b;
        this.b = vnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vna vnaVar = this.b;
        switch (b) {
            case 0:
                if (vnaVar.x) {
                    vnaVar.d();
                    break;
                }
                break;
            default:
                vnaVar.invalidateSelf();
                break;
        }
    }
}
