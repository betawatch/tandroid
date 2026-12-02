// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
