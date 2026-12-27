// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dua b;

    public /* synthetic */ cua(dua duaVar, byte b) {
        this.a = b;
        this.b = duaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dua duaVar = this.b;
        switch (b) {
            case 0:
                if (duaVar.x) {
                    duaVar.d();
                    break;
                }
                break;
            default:
                duaVar.invalidateSelf();
                break;
        }
    }
}
