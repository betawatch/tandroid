// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w1e b;

    public /* synthetic */ v1e(w1e w1eVar, byte b) {
        this.a = b;
        this.b = w1eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w1e w1eVar = this.b;
        switch (b) {
            case 0:
                w1eVar.F = null;
                if (w1eVar.G != -1) {
                    w1eVar.H.getNotificationCenter().j(w1eVar.G);
                    w1eVar.G = -1;
                    break;
                }
                break;
            default:
                w1eVar.F = null;
                if (w1eVar.G != -1) {
                    w1eVar.H.getNotificationCenter().j(w1eVar.G);
                    w1eVar.G = -1;
                    break;
                }
                break;
        }
    }
}
