// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vta b;

    public /* synthetic */ uta(vta vtaVar, byte b) {
        this.a = b;
        this.b = vtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vta vtaVar = this.b;
        switch (b) {
            case 0:
                if (vtaVar.x) {
                    vtaVar.d();
                    break;
                }
                break;
            default:
                vtaVar.invalidateSelf();
                break;
        }
    }
}
